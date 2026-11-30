package com.knithappens.model;
 
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
 
import com.knithappens.TestcontainersConfiguration;
import com.knithappens.repository.CommentRepository;
import com.knithappens.repository.ProjectRepository;
import com.knithappens.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;
 
/**
 * Runs against a real PostgreSQL (Testcontainers) with the real Flyway schema.
 * Each test rolls back, so the database stays clean.
 * Needs Docker. On a Mac with OrbStack: DOCKER_HOST=unix://$HOME/.orbstack/run/docker.sock
 */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
class DomainPersistenceTest {
 
    @Autowired UserRepository users;
    @Autowired ProjectRepository projects;
    @Autowired CommentRepository comments;
    @Autowired EntityManager entityManager;
 
    private User savedUser(String name) {
        return users.saveAndFlush(new User(name, name + "@example.com", "hash"));
    }
 
    @Test
    void savesAndLoadsAUserWithLowerCaseEmail() {
        users.saveAndFlush(new User("woolwizard", "Knitter@Example.com", "hash"));
        entityManager.clear();
        assertEquals("woolwizard", users.findByEmail("knitter@example.com").orElseThrow().getUsername());
    }
 
    @Test
    void savesAProjectWithPhotosInOrderAndAComment() {
        User author = savedUser("author");
        Project project = new Project(author, "Cozy scarf", "Cable pattern", Category.SHAWLS);
        project.addPhoto("first.jpg");
        project.addPhoto("second.png");
        projects.saveAndFlush(project);
        comments.saveAndFlush(new Comment(project, author, "Love the colors!"));
        entityManager.clear();
 
        Project loaded = projects.findById(project.getId()).orElseThrow();
        assertEquals(2, loaded.getPhotos().size());
        assertEquals("first.jpg", loaded.getPhotos().get(0).getFileName());
        assertEquals("second.png", loaded.getPhotos().get(1).getFileName());
        assertEquals(1, comments.findByProjectIdOrderByCreatedAtAsc(project.getId()).size());
    }
 
    @Test
    void refusesTwoUsersWithTheSameEmail() {
        savedUser("first");
        assertThrows(DataIntegrityViolationException.class,
                () -> users.saveAndFlush(new User("second", "first@example.com", "hash")));
    }
 
    @Test
    void refusesToDeleteAUserWhoStillHasProjects() { // ON DELETE RESTRICT
        User author = savedUser("author");
        projects.saveAndFlush(new Project(author, "Hat", "Warm", Category.HATS));
        Long authorId = author.getId();
        // Forget the objects in memory, so the delete really reaches the database
        // and the database (not Hibernate) says no.
        entityManager.clear();
 
        assertThrows(DataIntegrityViolationException.class, () -> {
            users.deleteById(authorId);
            users.flush();
        });
    }
 
    @Test
    void deletingAProjectDeletesItsPhotosAndComments() { // ON DELETE CASCADE
        User author = savedUser("author");
        Project project = new Project(author, "Hat", "Warm", Category.HATS);
        project.addPhoto("a.jpg");
        projects.saveAndFlush(project);
        comments.saveAndFlush(new Comment(project, author, "Nice"));
        Long projectId = project.getId();
        // Forget the objects in memory, so the database does the cascade, not Hibernate.
        entityManager.clear();
 
        projects.deleteById(projectId);
        projects.flush();
        entityManager.clear();
 
        assertEquals(0, comments.findByProjectIdOrderByCreatedAtAsc(projectId).size());
    }
}