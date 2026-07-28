package com.taller.blogapi.dto;

import com.taller.blogapi.model.Post;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class PostDTO {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private Long authorId;
    private String authorName; // opcional, para no exponer AuthorDTO completo
    private List<CommentDTO> comments;

    public PostDTO() {}

    public PostDTO(Long id, String title, String content, LocalDateTime createdAt,
                   Long authorId, String authorName, List<CommentDTO> comments) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.authorId = authorId;
        this.authorName = authorName;
        this.comments = comments;
    }

    public static PostDTO fromEntity(Post post) {
        List<CommentDTO> commentDTOs = post.getComments() == null ? List.of() :
                post.getComments().stream().map(CommentDTO::fromEntity).collect(Collectors.toList());

        return new PostDTO(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt(),
                post.getAuthor() != null ? post.getAuthor().getId() : null,
                post.getAuthor() != null ? post.getAuthor().getName() : null,
                commentDTos_safe(commentDTOs)
        );
    }

    private static List<CommentDTO> commentDTos_safe(List<CommentDTO> list) {
        return list;
    }

    // toEntity no asigna Author ni Comments; el Service se encarga
    public Post toEntity() {
        Post post = new Post();
        post.setId(this.id);
        post.setTitle(this.title);
        post.setContent(this.content);
        post.setCreatedAt(this.createdAt != null ? this.createdAt : LocalDateTime.now());
        return post;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public List<CommentDTO> getComments() { return comments; }
    public void setComments(List<CommentDTO> comments) { this.comments = comments; }
}
