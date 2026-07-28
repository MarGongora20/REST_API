package com.taller.blogapi.controller;

import com.taller.blogapi.dto.CommentDTO;
import com.taller.blogapi.model.Comment;
import com.taller.blogapi.service.CommentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<CommentDTO> getAll() {
        return commentService.findAll().stream().map(CommentDTO::fromEntity).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public CommentDTO getById(@PathVariable Long id) {
        return CommentDTO.fromEntity(commentService.findById(id));
    }

    @GetMapping("/post/{postId}")
    public List<CommentDTO> getByPost(@PathVariable Long postId) {
        return commentService.findByPostId(postId).stream().map(CommentDTO::fromEntity).collect(Collectors.toList());
    }

    @PostMapping
    public CommentDTO create(@RequestBody CommentDTO dto) {
        Comment saved = commentService.save(dto.toEntity(), dto.getPostId());
        return CommentDTO.fromEntity(saved);
    }

    @PutMapping("/{id}")
    public CommentDTO update(@PathVariable Long id, @RequestBody CommentDTO dto) {
        Comment updated = commentService.update(id, dto.toEntity());
        return CommentDTO.fromEntity(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        commentService.deleteById(id);
    }
}