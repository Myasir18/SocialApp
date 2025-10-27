package com.mecaps.socialApp.ServiceImpl;

import com.mecaps.socialApp.Entity.Post;
import com.mecaps.socialApp.Entity.User;
import com.mecaps.socialApp.Repository.PostRepository;
import com.mecaps.socialApp.Repository.UserRepository;
import com.mecaps.socialApp.Service.PostService;
import com.mecaps.socialApp.request.PostRequest;
import com.mecaps.socialApp.response.PostResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {
  private final PostRepository postRepository;
    private final UserRepository userRepository;
@Autowired
    public PostServiceImpl(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
    this.userRepository = userRepository;
}
//  public String createPost( Post request){
//   Post post = new Post();
//  post.setAuthor(request.getAuthor());
//
//   post.setContent(request.getContent());
//  post.setAuthor(request.getAuthor());
//   post.setPosetedAt(request.getPosetedAt());
//   repository.save(post);
//return " Post created Succesfully ";}
//   public List<Post> getPost(){
// return repository.findAll();
//}

//    public Post createPost(PostRequest postRequest){
//    Post post = new Post();
//
//    }

    public ResponseEntity<?> createPost(PostRequest postRequest){
    User user = userRepository.findById(postRequest.getAuthor())
            .orElseThrow(()-> new RuntimeException("user id not Found"));
    Post post = new Post();
    post.setContent(postRequest.getContent());
    post.setAuthor(user);
    Post save = postRepository.save(post);
    PostResponse postResponse = new PostResponse(save);
    return ResponseEntity.ok(postResponse);

    }

    public List<PostResponse> getPost(){
    List<Post> posts = postRepository.findAll();
    return posts.stream().map(PostResponse::new).toList();
    }

//public String updatePost( Post request , Long id){
//    Post post1 = postRepository.findById(id).orElseThrow(()->new RuntimeException("Not found"));
//post1.setAuthor(request.getAuthor());
//post1.setPosetedAt(request.getPosetedAt());
//post1.setContent(request.getContent());
//postRepository.save(post1);
//return "Data Updated Succesfully";
//
//}

    public PostResponse updatePost(Long id, PostRequest request) {
        Post post = postRepository.findById(id).orElseThrow(() -> new RuntimeException("post not found"));
    post.setContent(request.getContent());
Post save = postRepository.save(post);
return new PostResponse(save);
}
public String deletePost(Long id){
    postRepository.deleteById(id);
    return "data deleted by id";
}


}
