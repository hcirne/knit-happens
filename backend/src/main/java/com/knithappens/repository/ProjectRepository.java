package com.knithappens.repository;

import com.knithappens.model.Category;
import com.knithappens.model.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    /** The feed: newest first (UC3). */
    Page<Project> findAllByOrderByCreatedAtDesc(Pageable pageable);

    Page<Project> findByCategoryOrderByCreatedAtDesc(Category category, Pageable pageable);
}
