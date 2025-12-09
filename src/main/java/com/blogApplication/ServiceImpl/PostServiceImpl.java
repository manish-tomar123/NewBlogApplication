package com.blogApplication.ServiceImpl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.blogApplication.Entites.Categories;
import com.blogApplication.Entites.Post;
import com.blogApplication.Entites.User;
import com.blogApplication.Exception.ResourceNotFoundException;
import com.blogApplication.Payload.PostDto;
import com.blogApplication.Payload.PostResponse;
import com.blogApplication.Repository.CategoryRepo;
import com.blogApplication.Repository.PostRepo;
import com.blogApplication.Repository.UserRepo;
import com.blogApplication.Service.PostService;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepo postRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private ModelMapper modelMapper;

    // for creating post
    @Override
    public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId) {
        Categories categories = this.categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("CategoryID", "Category Id", categoryId));
        User user = this.userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "User id", userId));
        Post post = this.modelMapper.map(postDto, Post.class);

        //post.setImage("image");
        post.setAddedDate(new Date());
        post.setUser(user);
        post.setCategories(categories);
        Post newPost = this.postRepo.save(post);

        return this.modelMapper.map(newPost, PostDto.class);
    }

    // for updating post
    @Override
    public PostDto updatePost(PostDto postDto, Integer postId) {
        Post post = this.postRepo.findById(postId)
            .orElseThrow(() -> new ResourceNotFoundException("post", "postId", postId));
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setImage(postDto.getImage());
        Post updaPost = this.postRepo.save(post);
        return this.modelMapper.map(updaPost, PostDto.class);
    }

    // for deleting post
    @Override
    public void deletePost(Integer postId) {
        Post post = this.postRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("post", "post id", postId));
        this.postRepo.delete(post);
    }

    // get post by id
    @Override
    public PostDto getPostById(Integer postId) {
        Post post = this.postRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("post", "post id", postId));
        return this.modelMapper.map(post, PostDto.class);
    }

    // get all posts
    @Override
    public PostResponse getAllPosts(Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Post> pagePost = this.postRepo.findAll(pageable);
        List<Post> allPosts = pagePost.getContent();
        // List<Post> allPost = this.postRepo.findAll();
        List<PostDto> postsDto = allPosts.stream().map((post) -> this.modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());

        PostResponse postResponse = new PostResponse();
        postResponse.setContent(postsDto);
        postResponse.setPageNumber(pagePost.getNumber());
        postResponse.setPageSize(pagePost.getSize());
        postResponse.setTotalElements(pagePost.getTotalElements());
        postResponse.setTotalPages(pagePost.getTotalPages());
        postResponse.setLastPage(pagePost.isLast());

        return postResponse;
    }

    // get all posts by user
    @Override
    public List<PostDto> getAllPostsByUser(Integer userId) {
        User user = this.userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("user", "user id", userId));
        List<Post> posts = this.postRepo.findByUser(user);
        List<PostDto> postDtos = posts.stream().map((post) -> this.modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());
        return postDtos;
    }

    // get all posts by category
    @Override
    public List<PostDto> getAllPostsByCategory(Integer categoryId) {
        Categories categories = this.categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("category", "category id", categoryId));
        List<Post> posts = this.postRepo.findByCategories(categories);
        List<PostDto> postDtos = posts.stream().map((post) -> this.modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());
                /*if required than
                PostDto dto = modelMapper.map(post, PostDto.class);
                dto.setCategoryId(post.getCategories().getCategoryId());
                return dto;
                for frontend
                */
        return postDtos;
    }

    // searching post
    @Override
    public List<PostDto> searchPosts(String keyword) {
        List<Post> posts = this.postRepo.findByTitleContaining(keyword);
        List<PostDto> postDtos = posts.stream().map((post) -> this.modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());
        return postDtos;
    }

}
