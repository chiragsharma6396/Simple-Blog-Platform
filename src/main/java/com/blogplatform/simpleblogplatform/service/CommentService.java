package com.blogplatform.simpleblogplatform.service;

import com.blogplatform.simpleblogplatform.dto.CommentDto;
import com.blogplatform.simpleblogplatform.exception.ResourceNotFoundException;
import com.blogplatform.simpleblogplatform.model.Comment;
import com.blogplatform.simpleblogplatform.model.Post;
import com.blogplatform.simpleblogplatform.model.User;
import com.blogplatform.simpleblogplatform.repository.CommentRepository;
import com.blogplatform.simpleblogplatform.repository.UserRepository;
import com.blogplatform.simpleblogplatform.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    public CommentService(CommentRepository commentRepository,UserRepository userRepository,PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }


    @Transactional
    public void saveComment(Long postId, String username, CommentDto commentDto){
        Post post = postRepository.findById(postId)
                .orElseThrow(() ->new ResourceNotFoundException("Post not found with ID: " + postId));
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->new ResourceNotFoundException("User not found with username: " + username));

        Comment comment = new Comment();
        comment.setContent(commentDto.getContent());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setPost(post);
        comment.setUser(user);

        commentRepository.save(comment);
    }
}
