package com.example.graduate_work.repository;

import com.example.graduate_work.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByAdId(Long adId);
}
