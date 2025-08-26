package com.marvin.user.exception;

import lombok.Data;

@Data
public class APIErrorResponse {
    private int status;
    private String message;
    private String path;

    public APIErrorResponse(int status, String message, String path) {
        this.status = status;
        this.message = message;
        this.path = path;
    }
}
