package com.ebonycarp.stocky.tag;

import com.ebonycarp.stocky.dto.Tag;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class TagService {
    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

//    @Async
//    @TransactionalEventListener
    public Tag createTag(Tag tag) {
        return tagRepository.save(tag);
    }
//    @Async
//    @TransactionalEventListener
    public List<Tag> createTag(List<Tag> tags) {
        return tagRepository.saveAll(tags);
    }

    public Tag updateTag(Long id, Tag tagDetails) {
        Tag tag = tagRepository.findById(id).orElseThrow();
        tag.setName(tagDetails.getName());
        tag.setDescription(tagDetails.getDescription());
        return tagRepository.save(tag);
    }

    public void deleteTag(Long id) {
        tagRepository.deleteById(id);
    }

    public Tag getTag(Long id) {
        return tagRepository.findById(id).orElseThrow();
    }

    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }
}

