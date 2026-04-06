package com.aditya.blog.mappers;


import com.aditya.blog.domain.CreatePostRequest;
import com.aditya.blog.domain.UpdatePostRequest;
import com.aditya.blog.domain.dtos.CreatePostRequestDto;
import com.aditya.blog.domain.dtos.PostDto;
import com.aditya.blog.domain.dtos.UpdatePostRequestDto;
import com.aditya.blog.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {
    @Mapping(target = "author" ,source = "author")
    @Mapping(target = "category" ,source = "category")
    @Mapping(target = "tags" ,source = "tags")
    @Mapping(target = "status", source = "status")
    PostDto toDto(Post post);

    CreatePostRequest toCreatePostRequest(CreatePostRequestDto createPostRequestDto);
    UpdatePostRequest toUpdatePostRequest(UpdatePostRequestDto updatePostRequestDto);

}
