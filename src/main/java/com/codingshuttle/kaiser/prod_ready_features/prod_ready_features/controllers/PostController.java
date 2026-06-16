package com.codingshuttle.kaiser.prod_ready_features.prod_ready_features.controllers;

import com.codingshuttle.kaiser.prod_ready_features.prod_ready_features.dto.PostDTO;
import com.codingshuttle.kaiser.prod_ready_features.prod_ready_features.entities.PostEntity;
import com.codingshuttle.kaiser.prod_ready_features.prod_ready_features.repositories.PostRepository;
import com.codingshuttle.kaiser.prod_ready_features.prod_ready_features.services.PostService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostRepository postRepository;
    private final PostService postService;
    private final ModelMapper modelMapper;

    @GetMapping
    public List<PostDTO> getAllPosts(){
        return postService.getAllPosts();
    }

    @GetMapping("/{postId}")
    public PostDTO getPostById(@PathVariable Long postId){
        return postService.getPostById(postId);
    }


    @PostMapping
    public PostDTO createNewPost(@RequestBody PostDTO inputPost){
        return postService.createNewPost(inputPost);
    }
}
