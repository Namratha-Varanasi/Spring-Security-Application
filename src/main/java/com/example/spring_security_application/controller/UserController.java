package com.example.spring_security_application.controller;

import com.example.spring_security_application.model.UserList;
import com.example.spring_security_application.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserList registerUser(@RequestBody(required = false) UserList user){
        return userService.registerUser(user);
    }

    @PostMapping("/userLogin")
    public ResponseEntity<?> login(@RequestBody(required = false) UserList user)
    {
        System.out.println(user);
        if(user == null)
        {
            return new ResponseEntity<>("No User defined", HttpStatus.BAD_REQUEST);
        }
        String message = userService.verify(user);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}
