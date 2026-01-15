package com.aman.JobListing.repository;

import com.aman.JobListing.model.Post;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;



public interface SearchRepository {

    List<Post> findByText(String text);
    }


