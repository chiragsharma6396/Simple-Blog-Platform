package com.blogplatform.simpleblogplatform.dto;

import jakarta.validation.constraints.NotEmpty;

public class CommentDto {

    @NotEmpty(message = "Comment cannot be empty.")
    private String content;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
