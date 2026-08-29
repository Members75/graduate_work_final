package com.example.graduate_work.repository;

import com.example.graduate_work.model.Ad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdRepository extends JpaRepository<Ad, Long> {
    List<Ad> findByAuthorId(Long authorId);
}
