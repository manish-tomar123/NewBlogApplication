package com.blogApplication.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blogApplication.Payload.PostDto;
import com.blogApplication.Payload.PostResponse;

@Service
public interface PostService {

    //create post
    PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);

    //update post
    PostDto updatePost(PostDto postDto, Integer postId);

    //delete post
    void deletePost(Integer postId);

    //get post by id
    PostDto getPostById(Integer postId);

    //get all posts
    PostResponse getAllPosts(Integer pageNumber, Integer pageSize);
    
    //get all posts by user
    List<PostDto> getAllPostsByUser(Integer userId);

    //get all posts by category
    List<PostDto> getAllPostsByCategory(Integer categoryId);

    //search posts
    List<PostDto> searchPosts(String keyword);

}
