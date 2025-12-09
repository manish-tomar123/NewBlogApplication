package com.blogApplication.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogApplication.Entites.Categories;
import com.blogApplication.Entites.Post;
import com.blogApplication.Entites.User;

public interface PostRepo extends JpaRepository<Post, Integer> {

     List<Post> findByUser(User user);

     List<Post> findByCategories(Categories categories);

     List<Post> findByTitleContaining(String keyword);
}
