package com.taller.blogapi.controller;

import com.taller.blogapi.dto.AuthorDTO;
import com.taller.blogapi.model.Author;
import com.taller.blogapi.service.AuthorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<AuthorDTO> getAll() {
        return authorService.findAll().stream().map(AuthorDTO::fromEntity).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public AuthorDTO getById(@PathVariable Long id) {
        return AuthorDTO.fromEntity(authorService.findById(id));
    }

    @PostMapping
    public AuthorDTO create(@RequestBody AuthorDTO dto) {
        Author saved = authorService.save(dto.toEntity());
        return AuthorDTO.fromEntity(saved);
    }

    @PutMapping("/{id}")
    public AuthorDTO update(@PathVariable Long id, @RequestBody AuthorDTO dto) {
        Author updated = authorService.update(id, dto.toEntity());
        return AuthorDTO.fromEntity(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        authorService.deleteById(id);
    }
}