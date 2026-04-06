package com.aditya.blog.services;
import com.aditya.blog.domain.entities.Tag;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;


public interface TagService {
    List<Tag> getTags();
    List<Tag> createTags(Set<String> tagsName);
    void deleteTag(UUID id);
    Tag getTagById(UUID id);
    List<Tag> getTagByIds(Set<UUID> ids);

}
