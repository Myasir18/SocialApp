package com.mecaps.socialApp.Controller;

import com.mecaps.socialApp.Entity.Comment;
import com.mecaps.socialApp.ServiceImpl.CommentServiceImpl;
import com.mecaps.socialApp.request.CommentRequest;
import com.mecaps.socialApp.response.CommentResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {
    final private CommentServiceImpl service;

    public CommentController(CommentServiceImpl service) {
        this.service = service;
    }

    @PostMapping("/create")
    public CommentResponse createComment(@RequestBody CommentRequest request){
      return  service.createComment(request);

    }
    @GetMapping("/get")
public List<CommentResponse> getComment(){
        return service.getcomment();
    }
@GetMapping ("/get/{id}")
public  Comment getByid(@PathVariable Long id){
        return service.getbyId(id);
}
//    @PutMapping("/update/{id}")
//    public Comment updatecomment(@RequestBody Comment request, @PathVariable Long id) {
//        return service.updateComment(request, id);}
@PutMapping("/update/{id}")
public CommentResponse updatecomment(@RequestBody CommentRequest request, @PathVariable Long id) {
    return service.updateComment(id, request);
}

    @DeleteMapping("delete/{id}")
    public String deletecomment(@PathVariable Long id){
        return service.deleteComment(id);
    }
}
