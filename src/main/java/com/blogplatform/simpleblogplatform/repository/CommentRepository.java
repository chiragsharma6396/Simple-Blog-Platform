package com.blogplatform.simpleblogplatform.repository;

import com.blogplatform.simpleblogplatform.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Long> {
}
