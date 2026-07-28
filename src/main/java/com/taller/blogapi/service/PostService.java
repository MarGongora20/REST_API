package com.taller.blogapi.service;

import com.taller.blogapi.model.Author;
import com.taller.blogapi.model.Post;
import com.taller.blogapi.repository.AuthorRepository;
import com.taller.blogapi.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final AuthorRepository authorRepository;

    public PostService(PostRepository postRepository, AuthorRepository authorRepository) {
        this.postRepository = postRepository;
        this.authorRepository = authorRepository;
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Post findById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post no encontrado con id: " + id));
    }

    public List<Post> findByAuthorId(Long authorId) {
        return postRepository.findByAuthorId(authorId);
    }

    @Transactional
    public Post save(Post post, Long authorId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + authorId));
        post.setAuthor(author);
        return postRepository.save(post);
    }

    @Transactional
    public Post update(Long id, Post data) {
        Post existing = findById(id);
        existing.setTitle(data.getTitle());
        existing.setContent(data.getContent());
        return postRepository.save(existing);
    }

    @Transactional
    public void deleteById(Long id) {
        Post existing = findById(id);
        postRepository.delete(existing);
    }
}
