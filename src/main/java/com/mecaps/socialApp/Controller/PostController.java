package com.mecaps.socialApp.Controller;

import com.mecaps.socialApp.ServiceImpl.PostServiceImpl;
import com.mecaps.socialApp.request.PostRequest;
import com.mecaps.socialApp.response.PostResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {
    final private PostServiceImpl service;

@Autowired
    public PostController(PostServiceImpl service) {
        this.service = service;
    }
    @GetMapping("/get")
    public List<PostResponse> getAllPost(){
    return service.getPost();
    }
@PostMapping("/create")
public ResponseEntity<?> createPost(@RequestBody PostRequest postRequest){
    return service.createPost(postRequest);
}
//    public String createPost(@RequestBody Post request){
//    return service.createPost(request);
//}
//@PutMapping("/update/{id}")
//    public String updatePost(@RequestBody Post request, @PathVariable Long id){
//    return service.updatePost(request, id);
//}'

    @PutMapping("/update/{id}")
    public PostResponse updatePost(@PathVariable Long id, @RequestBody PostRequest request){
    return service.updatePost(id,request);
    }
@DeleteMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id){
    return service.deletePost(id);
}


}
