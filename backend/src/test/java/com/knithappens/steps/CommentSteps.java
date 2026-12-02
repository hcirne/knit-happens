package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.knithappens.model.Category;
import com.knithappens.model.Comment;
import com.knithappens.model.Project;
import com.knithappens.model.User;
import com.knithappens.repository.CommentRepository;
import com.knithappens.repository.ProjectRepository;
import com.knithappens.repository.UserRepository;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

/** UC-05: Comment on project. */
public class CommentSteps {

    private final World world;
    private final UserRepository users;
    private final ProjectRepository projects;
    private final CommentRepository comments;

    private String writtenText;

    public CommentSteps(World world, UserRepository users, ProjectRepository projects, CommentRepository comments) {
        this.world = world;
        this.users = users;
        this.projects = projects;
        this.comments = comments;
    }

    @Given("I am viewing a project")
    public void iAmViewingAProject() throws Exception {
        User creator = users.save(new User(world.username("creator"), world.email("creator@example.com"), "not-a-real-hash"));
        Project project = new Project(creator, world.username("Seaside sweater"), "Top-down raglan in light merino.",
                Category.SWEATERS);
        project.addPhoto("11111111-1111-1111-1111-111111111111.png");
        world.projectId = projects.save(project).getId();
        world.get("/api/projects/" + world.projectId);
        assertEquals(200, world.status, world.body);
    }

    /** UC5, alternative flow A2: the creator deletes the project while the user is writing. */
    @Given("the project was removed by its creator")
    public void theProjectWasRemovedByItsCreator() {
        projects.deleteById(world.projectId);
    }

    @When("I write {string} in the comment field")
    public void iWriteInTheCommentField(String text) {
        writtenText = text;
        world.form.put("body", text);
    }

    /** UC5, alternative flow A1. */
    @When("I leave the comment field empty")
    public void iLeaveTheCommentFieldEmpty() {
        world.form.put("body", "");
    }

    @Then("my comment should be saved")
    @Transactional(readOnly = true)
    public void myCommentShouldBeSaved() {
        assertEquals(201, world.status, world.body);
        List<Comment> saved = comments.findByProjectIdOrderByCreatedAtAsc(world.projectId);
        assertEquals(1, saved.size(), "expected exactly one comment");
        assertEquals(writtenText, saved.get(0).getBody());
    }

    @Then("I should see my comment under the project")
    public void iShouldSeeMyCommentUnderTheProject() throws Exception {
        world.get("/api/projects/" + world.projectId + "/comments");
        assertEquals(200, world.status, world.body);
        assertTrue(world.body.contains(writtenText), "comment text missing: " + world.body);
        assertTrue(world.body.contains("\"username\":\"" + world.username("loggedin") + "\""),
                "author missing: " + world.body);
    }

    /** UC5, alternative flow A2. */
    @Then("I should see an error that the project no longer exists")
    public void iShouldSeeAnErrorThatTheProjectNoLongerExists() {
        assertEquals(404, world.status, world.body);
        assertTrue(world.body.contains("This project no longer exists."), world.body);
    }

    @Then("no comment should be saved")
    @Transactional(readOnly = true)
    public void noCommentShouldBeSaved() {
        assertTrue(comments.findAll().stream().noneMatch(c -> c.getAuthor().getId().equals(world.userId)),
                "a comment of this user was saved");
    }
}
