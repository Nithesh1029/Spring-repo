package com.nithesh.campusconnect.controller;


import com.nithesh.campusconnect.dto.SignUpRequest;
import com.nithesh.campusconnect.dto.LoginRequest;
import com.nithesh.campusconnect.repository.UserRepository;
import com.nithesh.campusconnect.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @PostMapping("/signup")
    public String signup(
            @RequestBody SignUpRequest request
            ){
        return authService.signup(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request){
         return authService.login(request);

    }
}
