package com.aditya.blog.services.impl;

import com.aditya.blog.domain.CreatePostRequest;
import com.aditya.blog.domain.PostStatus;
import com.aditya.blog.domain.UpdatePostRequest;
import com.aditya.blog.domain.entities.Category;
import com.aditya.blog.domain.entities.Post;
import com.aditya.blog.domain.entities.Tag;
import com.aditya.blog.domain.entities.User;
import com.aditya.blog.repositories.PostRepository;
import com.aditya.blog.services.CategoryService;
import com.aditya.blog.services.PostService;
import com.aditya.blog.services.TagService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {


    private final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;

    private static final int Words_Per_Minute = 200;


    @Override
    public Post getPost(UUID id) {
       return postRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Post not found"));

    }

    @Override
    @Transactional(readOnly = true)
    public List<Post> getAllPosts(UUID categoryId, UUID tagId) {
        if(categoryId != null && tagId != null){
           Category category = categoryService.getCategoryById(categoryId);
           Tag tag = tagService.getTagById(tagId);
           return postRepository.findAllByStatusAndCategoryAndTagsContaining(PostStatus.PUBLISHED, category, tag);
        }

        if(categoryId != null){
            Category category = categoryService.getCategoryById(categoryId);
            return postRepository.findAllByStatusAndCategory(PostStatus.PUBLISHED, category);
        }

        if(tagId != null){
           Tag tag = tagService.getTagById(tagId);
           return postRepository.findAllByStatusAndTagsContaining(PostStatus.PUBLISHED, tag);
        }

        return postRepository.findAllByStatus(PostStatus.PUBLISHED);
    }

    @Override
    public List<Post> getDraftPosts(User user) {
        return postRepository.findAllByAuthorAndStatus(user, PostStatus.DRAFT);
    }

    @Transactional
    @Override
    public Post createPost(User user, CreatePostRequest createPostRequest) {
        Post newPost = new Post();
        newPost.setTitle(createPostRequest.getTitle());
        newPost.setContent(createPostRequest.getContent());
        System.out.println(createPostRequest.getContent());
        newPost.setStatus(createPostRequest.getStatus());
        newPost.setAuthor(user);
        newPost.setReadingTime(calculateReadingTime(createPostRequest.getContent()));

        Category category = categoryService.getCategoryById(createPostRequest.getCategoryId());

        newPost.setCategory(category);
        Set<UUID> tagIds = createPostRequest.getTagIds();
        List<Tag> tags = tagService.getTagByIds(tagIds);
        newPost.setTags(new HashSet<>(tags));
        return postRepository.save(newPost);
    }

    @Transactional
    @Override
    public Post updatePost(UUID id, UpdatePostRequest updatePostRequestDto) {
       Post exitingPost =  postRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Post does nto exist with id " + id));
       exitingPost.setTitle(updatePostRequestDto.getTitle());
       exitingPost.setContent(updatePostRequestDto.getContent());
       exitingPost.setStatus(updatePostRequestDto.getStatus());
       exitingPost.setReadingTime(calculateReadingTime(updatePostRequestDto.getContent()));

       UUID updatePostRequestCategoryId = updatePostRequestDto.getCategoryId();
       if(!exitingPost.getCategory().getId().equals(updatePostRequestCategoryId)){
           Category newCategory = categoryService.getCategoryById(updatePostRequestCategoryId);
           exitingPost.setCategory(newCategory);
       }

       Set<UUID> existingTagIds = exitingPost.getTags().stream().map(Tag::getId).collect(Collectors.toSet());
       Set<UUID> updatePostRequestTagsIds = updatePostRequestDto.getTagIds();
       if(!existingTagIds.equals(updatePostRequestTagsIds)){
           List<Tag> newTags = tagService.getTagByIds(updatePostRequestTagsIds);
           exitingPost.setTags(new HashSet<>(newTags));
       }

       return postRepository.save(exitingPost);
    }

    @Override
    public void deletePost(UUID id) {
        Post post = getPost(id);
        postRepository.delete(post);
    }

    private Integer calculateReadingTime(String content){
        if(content == null || content.isEmpty()){
            return 0;
        }

        int wordCount = content.trim().split("\\s+").length;
        return (int) Math.ceil((double) wordCount / Words_Per_Minute);
    }
}
