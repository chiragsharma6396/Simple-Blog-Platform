package com.blogplatform.simpleblogplatform.service;

import com.blogplatform.simpleblogplatform.exception.ResourceNotFoundException;
import com.blogplatform.simpleblogplatform.model.Post;
import com.blogplatform.simpleblogplatform.model.User;
import com.blogplatform.simpleblogplatform.repository.PostRepository;
import com.blogplatform.simpleblogplatform.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public Page<Post> findAll(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    public Optional<Post> findById(Long id) {
        return postRepository.findById(id);
    }

    public Post save(Post post) {
        if(post.getId()==null){
            post.setCreatedAt(LocalDateTime.now());
        }
        return postRepository.save(post);
    }

    public void delete(Long id) {
        postRepository.deleteById(id);
    }

    @Transactional
    public Post savePost(Post postFromForm , String username) {
        if(postFromForm.getId()==null){
            User author = userRepository.findByUsername(username)
                    .orElseThrow(() -> new IllegalArgumentException("Cannot Found user with username: "+ username));
            postFromForm.setUser(author);
            postFromForm.setCreatedAt(LocalDateTime.now());
            return postRepository.save(postFromForm);
        }
        else{
            Post existingPost = postRepository.findById(postFromForm.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Post Not Found with ID: "+ postFromForm.getId()));
            existingPost.setTitle(postFromForm.getTitle());
            existingPost.setContent(postFromForm.getContent());
            return postRepository.save(existingPost);
        }
    }

    public Page<Post> searchByTitle(String keyword, Pageable pageable) {
        return postRepository.findByTitleContainingIgnoreCase(keyword, pageable);
    }
}
