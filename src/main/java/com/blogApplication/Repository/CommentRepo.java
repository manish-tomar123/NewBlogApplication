package com.blogApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogApplication.Entites.Comments;

public interface CommentRepo extends JpaRepository<Comments,Integer> {

}
