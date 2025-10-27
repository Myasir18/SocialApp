package com.mecaps.socialApp.response;

import com.mecaps.socialApp.Entity.Post;

public class PostResponse {
    private String content;
    private String userName;
    private String postedAt;

    public PostResponse(Post post) {
        this.content = post.getContent();
        this.postedAt= post.getPosetedAt();
        this.userName = post.getAuthor().getUserName();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.content = userName;
    }

    public String getPostedAt() {
        return postedAt;
    }

    public void setPostedAt(String postedAt) {
        this.postedAt = postedAt;
    }
}
