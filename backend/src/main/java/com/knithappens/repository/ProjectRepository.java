package com.knithappens.repository;

import com.knithappens.model.Category;
import com.knithappens.model.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    /** The feed: newest first (UC3). The author is loaded together with the project (one query, not 50). */
    @EntityGraph(attributePaths = "author")
    Page<Project> findAllByOrderByCreatedAtDesc(Pageable pageable);

    @EntityGraph(attributePaths = "author")
    Page<Project> findByCategoryOrderByCreatedAtDesc(Category category, Pageable pageable);

    /** Used by the tests: how many projects does this user have? */
    long countByAuthorId(Long authorId);
}
