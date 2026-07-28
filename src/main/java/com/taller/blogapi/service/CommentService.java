package com.taller.blogapi.service;

import com.taller.blogapi.model.Comment;
import com.taller.blogapi.model.Post;
import com.taller.blogapi.repository.CommentRepository;
import com.taller.blogapi.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    public List<Comment> findAll() {
        return commentRepository.findAll();
    }

    public Comment findById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado con id: " + id));
    }

    public List<Comment> findByPostId(Long postId) {
        return commentRepository.findByPostId(postId);
    }

    @Transactional
    public Comment save(Comment comment, Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post no encontrado con id: " + postId));
        comment.setPost(post);
        return commentRepository.save(comment);
    }

    @Transactional
    public Comment update(Long id, Comment data) {
        Comment existing = findById(id);
        existing.setText(data.getText());
        return commentRepository.save(existing);
    }

    @Transactional
    public void deleteById(Long id) {
        Comment existing = findById(id);
        commentRepository.delete(existing);
    }
}
