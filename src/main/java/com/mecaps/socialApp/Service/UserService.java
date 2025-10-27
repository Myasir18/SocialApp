package com.mecaps.socialApp.Service;

import com.mecaps.socialApp.Entity.User;
import com.mecaps.socialApp.response.UserResponse;
import com.mecaps.socialApp.request.UserRequest;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {


    ResponseEntity<?> createUser(UserRequest request);

    List<User> getUserByNameUsingCriteriaAPI(String userName);

        List<UserResponse> getAllUser();

//    User getByemail(String email);

    UserResponse getUpdate(UserRequest request, Long id);

    //UserResponse updateUser(Long id, UserRequest userRequest);

    String deleteUser(Long id);
    }

