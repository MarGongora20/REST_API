package com.taller.blogapi.dto;

import com.taller.blogapi.model.Author;

public class AuthorDTO {
    private Long id;
    private String name;
    private String email;

    public AuthorDTO() {}

    public AuthorDTO(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public static AuthorDTO fromEntity(Author author) {
        return new AuthorDTO(author.getId(), author.getName(), author.getEmail());
    }

    public Author toEntity() {
        Author author = new Author();
        author.setId(this.id);
        author.setName(this.name);
        author.setEmail(this.email);
        return author;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
