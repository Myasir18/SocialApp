package com.mecaps.socialApp.ServiceImpl;

import com.mecaps.socialApp.Entity.Comment;
import com.mecaps.socialApp.Entity.Post;
import com.mecaps.socialApp.Entity.User;
import com.mecaps.socialApp.Repository.CommentRepository;
import com.mecaps.socialApp.Repository.PostRepository;
import com.mecaps.socialApp.Repository.UserRepository;
import com.mecaps.socialApp.Service.CommentService;
import com.mecaps.socialApp.request.CommentRequest;
import com.mecaps.socialApp.response.CommentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    final private CommentRepository repository;
    final private UserRepository userRepository;
    final private PostRepository postRepository;
    @Autowired
    public CommentServiceImpl(CommentRepository repository, UserRepository userRepository, PostRepository postRepository ) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }
    public CommentResponse createComment(CommentRequest request){
        User user = userRepository.findById(request.getAuthorID()).orElseThrow(()->new RuntimeException("id not find"));
        Post post = postRepository.findById(request.getPostID()).orElseThrow(()->new RuntimeException("id not find"));
        Comment comment = new Comment();

        comment.setCommentString(request.getCommentString());

        comment.setAuthor(user);
        comment.setPostID(post);
       Comment save =  repository.save(comment);
       return  new CommentResponse(save);
    }
//    public List<Comment> getComment(){
//return repository.findAll();
//    }

    public List<CommentResponse> getcomment(){
        List<Comment>comments = repository.findAll();
        return comments.stream().map(CommentResponse::new).toList();
    }
//public Comment updateComment(Comment request , Long id){
//        Comment comment1 = repository.findById(id).orElseThrow(()->new RuntimeException("DaTA NOT FOUND"));
//comment1.setPostID(request.getPostID());
//comment1.setAuthor(request.getAuthor());
//comment1.setId(request.getId());
//comment1.setCommentString(request.getCommentString());
//comment1.setCommentedAt(request.getCommentedAt());
// Comment save =  repository.save(comment1);
//return save;
//
//    }

    public CommentResponse updateComment(Long id, CommentRequest request){
        Comment comment = repository.findById(id).orElseThrow(()->new RuntimeException("not found comment"));
        comment.setCommentString(request.getCommentString());
        Comment save = repository.save(comment);
        return  new CommentResponse(save);
    }


    public String deleteComment(Long id){
       Comment comment = repository.findById(id).orElseThrow(()->new RuntimeException("id not found"));
        repository.deleteById(id);
        return "data deleted Succesfully";
    }


    public Comment getbyId(Long id) {
        Comment comment = repository.findById(id).orElseThrow(()->new RuntimeException("id not found"));
    return comment;
    }
}



