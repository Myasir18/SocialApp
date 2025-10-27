package com.mecaps.socialApp.Exception;

import java.time.LocalDateTime;

public class ErrorResponse {
    private LocalDateTime createTime;
    private String message;

    public ErrorResponse(LocalDateTime createTime, String message) {
        this.createTime = createTime;
        this.message = message;
    }
}
