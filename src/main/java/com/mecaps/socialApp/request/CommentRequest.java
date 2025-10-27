package com.mecaps.socialApp.request;

import com.mecaps.socialApp.Entity.Post;

public class CommentRequest {
    private String commentString;
    private Long postID;
    private Long authorID;

    public String getCommentString() {
        return commentString;
    }

    public void setCommentString(String commentString) {
        this.commentString = commentString;
    }

    public Long getPostID() {
        return postID;
    }

    public void setPostID(Long postID) {
        this.postID = postID;

    }

    public Long getAuthorID() {
        return authorID;
    }

    public void setAuthorID(Long authorID) {
        this.authorID = authorID;
    }
}
