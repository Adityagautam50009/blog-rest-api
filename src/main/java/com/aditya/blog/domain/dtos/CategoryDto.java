package com.aditya.blog.domain.dtos;

import com.aditya.blog.domain.entities.Post;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryDto {
    private UUID id;
    private String name;
    private long postCount;

    public CategoryDto(UUID id, String name, List<Post> posts) {
    }
}
