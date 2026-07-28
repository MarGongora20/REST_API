package com.taller.blogapi.controller;

import com.taller.blogapi.dto.PostDTO;
import com.taller.blogapi.model.Post;
import com.taller.blogapi.service.PostService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public List<PostDTO> getAll() {
        return postService.findAll().stream().map(PostDTO::fromEntity).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public PostDTO getById(@PathVariable Long id) {
        return PostDTO.fromEntity(postService.findById(id));
    }

    @GetMapping("/author/{authorId}")
    public List<PostDTO> getByAuthor(@PathVariable Long authorId) {
        return postService.findByAuthorId(authorId).stream().map(PostDTO::fromEntity).collect(Collectors.toList());
    }

    @PostMapping
    public PostDTO create(@RequestBody PostDTO dto) {
        Post saved = postService.save(dto.toEntity(), dto.getAuthorId());
        return PostDTO.fromEntity(saved);
    }

    @PutMapping("/{id}")
    public PostDTO update(@PathVariable Long id, @RequestBody PostDTO dto) {
        Post updated = postService.update(id, dto.toEntity());
        return PostDTO.fromEntity(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        postService.deleteById(id);
    }
}
