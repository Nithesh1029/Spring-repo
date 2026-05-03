package com.nithesh.campusconnect.service;


import com.nithesh.campusconnect.dto.LoginRequest;
import com.nithesh.campusconnect.dto.SignUpRequest;
import com.nithesh.campusconnect.entity.User;
import com.nithesh.campusconnect.repository.UserRepository;
import com.nithesh.campusconnect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
    public String signup(SignUpRequest request){
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            return "User already exists";
        }
        User user =new User();
        user.setFirstname(request.getFirstname());
        user.setLastname(request.getLastname());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
        userRepository.save(user);
        return "user signed up successfully";

    }


@Autowired
private JwtUtil jwtUtil;

    public String login(LoginRequest request){

        Optional<User>existingUser =userRepository.findByEmail(request.getEmail());


        if(existingUser.isEmpty()){
            return "User not found";
        }

        User user = existingUser.get();
        boolean matches= passwordEncoder.matches(request.getPassword(), user.getPassword());
        if(!matches){
            return "Invalid Password";
        }
        return jwtUtil.generateToken(user.getEmail());



    }
}
