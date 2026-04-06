package com.aditya.blog.services;

import com.aditya.blog.domain.CreatePostRequest;
import com.aditya.blog.domain.UpdatePostRequest;
import com.aditya.blog.domain.entities.Post;
import com.aditya.blog.domain.entities.User;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

public interface PostService {
    Post getPost(UUID id);
    List<Post> getAllPosts(UUID categoryId, UUID tagId);
    List<Post> getDraftPosts(User user);
    Post createPost(User user, CreatePostRequest createPostRequestDto);
    Post updatePost(UUID id, UpdatePostRequest updatePostRequestDto);
    void deletePost(UUID id);
}
