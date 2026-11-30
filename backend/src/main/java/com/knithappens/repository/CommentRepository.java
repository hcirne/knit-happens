package com.knithappens.repository;

import com.knithappens.model.Comment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByProjectIdOrderByCreatedAtAsc(Long projectId);
}
