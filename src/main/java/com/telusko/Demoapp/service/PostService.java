package com.telusko.Demoapp.service;

import com.telusko.Demoapp.payload.PostDto;
import com.telusko.Demoapp.payload.PostResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PostService {

    PostDto createPost(PostDto postDto);

    PostResponse getAllPosts(int pageNo, int pageSize, String sortBy,String sortDir);

    PostDto getPostById(Long id);

    PostDto updatePost(Long id, PostDto postDto);

    void deletePost(Long id);

    List<PostDto> getPostsByCategory(Long categoryId);

}
