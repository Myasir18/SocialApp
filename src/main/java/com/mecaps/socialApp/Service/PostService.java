package com.mecaps.socialApp.Service;

import com.mecaps.socialApp.request.PostRequest;
import com.mecaps.socialApp.response.PostResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PostService {
    public ResponseEntity<?> createPost(PostRequest postRequest);
    public List<PostResponse> getPost();
    public PostResponse updatePost(Long id, PostRequest request);
    public String deletePost(Long id);
}
