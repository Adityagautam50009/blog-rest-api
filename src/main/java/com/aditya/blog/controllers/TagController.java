package com.aditya.blog.controllers;


import com.aditya.blog.domain.dtos.CreateTagsRequest;
import com.aditya.blog.domain.dtos.TagResponse;
import com.aditya.blog.domain.entities.Tag;
import com.aditya.blog.mappers.TagMapper;
import com.aditya.blog.services.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private final TagMapper tagMapper;
    @GetMapping
    public ResponseEntity<List<TagResponse>> getAllTags() {
        List<Tag> tags = tagService.getTags();
        List<TagResponse> tagResponsed = tags.stream().map(tagMapper::toTagResponse).toList();
        return ResponseEntity.ok(tagResponsed);
    }

    @PostMapping
    public ResponseEntity<List<TagResponse>> createTags(@RequestBody @Valid CreateTagsRequest createTagsRequest) {
       List<Tag> savedTags = tagService.createTags(createTagsRequest.getNames());
       List<TagResponse> createdTagResponses = savedTags.stream().map(tagMapper::toTagResponse).toList();
       return new ResponseEntity<>(
               createdTagResponses, HttpStatus.CREATED
       );
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteTags(@PathVariable UUID id) {
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }

}
