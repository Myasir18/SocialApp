package com.mecaps.socialApp.Exception;

public class UserNotFoundException  extends RuntimeException {
    public UserNotFoundException(String message)  {
        super(message);
    }
}
