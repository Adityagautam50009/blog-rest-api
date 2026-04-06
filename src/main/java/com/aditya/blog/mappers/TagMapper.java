package com.aditya.blog.mappers;

import com.aditya.blog.domain.PostStatus;
import com.aditya.blog.domain.dtos.TagResponse;
import com.aditya.blog.domain.entities.Post;
import com.aditya.blog.domain.entities.Tag;
import org.mapstruct.*;

import java.util.Set;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TagMapper {
    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
    TagResponse toTagResponse(Tag tag);

    @Named("calculatePostCount")
    default Integer calculatePostCount(Set<Post> posts) {
        if(posts==null || posts.isEmpty()) return 0;

        return (int) posts.stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getStatus()))
                .count();
    }
}
