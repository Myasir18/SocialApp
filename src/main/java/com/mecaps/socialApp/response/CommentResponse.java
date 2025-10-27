package com.mecaps.socialApp.response;

import com.mecaps.socialApp.Entity.Comment;
import com.mecaps.socialApp.Entity.User;

public class CommentResponse {
    private String commentString;
    private String commentedAt;
    private String userName;


    public CommentResponse(Comment comment) {
       this.commentString = comment.getCommentString();
       this.commentedAt = comment.getCommentedAt();
       this.userName = comment.getAuthor().getUserName();
    }

    public String getCommentString() {
        return commentString;
    }

    public void setCommentString(String commentString) {
        this.commentString = commentString;
    }

    public String getCommentedAt() {
        return commentedAt;
    }

    public void setCommentedAt(String commentedAt) {
        this.commentedAt = commentedAt;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
