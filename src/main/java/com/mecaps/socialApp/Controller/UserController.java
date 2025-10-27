package com.mecaps.socialApp.Controller;

import com.mecaps.socialApp.Entity.User;
import com.mecaps.socialApp.Service.UserService;
import com.mecaps.socialApp.request.UserRequest;
import com.mecaps.socialApp.response.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/User")
public class UserController {
final private UserService userService;
@Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createUser(@RequestBody UserRequest request){
    return userService.createUser(request);
    }
    @GetMapping("/get")
    public List<UserResponse>  getAllUser(){
    return userService.getAllUser();
    }
//    @PutMapping("/update/{id}")
//    public String updateUser(@RequestBody User request,@PathVariable Long id){
//       return service.getUpdate(request,id);
    @PutMapping("/update/{id}")
    public UserResponse getupdate(@RequestBody UserRequest request,@PathVariable Long id){
       return userService.getUpdate(request,id);

    }
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id){
    return userService.deleteUser(id);
    }

}
