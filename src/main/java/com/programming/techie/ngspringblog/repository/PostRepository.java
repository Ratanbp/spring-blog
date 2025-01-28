package com.programming.techie.ngspringblog.repository;

import com.programming.techie.ngspringblog.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
