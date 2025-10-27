package com.mecaps.socialApp.Service;

import com.mecaps.socialApp.Entity.Comment;
import com.mecaps.socialApp.request.CommentRequest;
import com.mecaps.socialApp.response.CommentResponse;

import java.util.List;

public interface CommentService {
    public CommentResponse createComment(CommentRequest request);
    public List<CommentResponse> getcomment();
    public CommentResponse updateComment(Long id, CommentRequest request);
    public String deleteComment(Long id);
    public Comment getbyId(Long id);
}
