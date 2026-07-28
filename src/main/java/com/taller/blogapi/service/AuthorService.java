package com.taller.blogapi.service;

import com.taller.blogapi.model.Author;
import com.taller.blogapi.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + id));
    }

    @Transactional
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @Transactional
    public Author update(Long id, Author data) {
        Author existing = findById(id);
        existing.setName(data.getName());
        existing.setEmail(data.getEmail());
        return authorRepository.save(existing);
    }

    @Transactional
    public void deleteById(Long id) {
        Author existing = findById(id);
        authorRepository.delete(existing);
    }
}
