package com.aman.JobListing.controller;

import com.aman.JobListing.model.Post;
import com.aman.JobListing.repository.PostRepository;

import com.aman.JobListing.repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping(value="/job")
@CrossOrigin(origins="https://localhost:3000")
public class PostController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private SearchRepository searchRepository;



    @GetMapping("/allPosts")
    @CrossOrigin(origins="https://localhost:3000")
    public List<Post> getAllPosts(){

        return postRepository.findAll();

    }

    @GetMapping("/posts/{text}")
    @CrossOrigin(origins="https://localhost:3000")
    public List<Post> search(@PathVariable String text){
        return searchRepository.findByText(text);
    }

    @PostMapping("/post")
    @CrossOrigin(origins="https://localhost:3000")
    public Post addPost(@RequestBody Post post){
        return postRepository.save(post);
    }


}
