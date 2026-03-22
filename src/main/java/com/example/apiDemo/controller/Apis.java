package com.example.apiDemo.controller;

import com.example.apiDemo.db.UserDetailsRepository;
import com.example.apiDemo.modle.UserDetails;
import com.example.apiDemo.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class Apis {

    @Autowired
    private JwtService jwtService;

    @GetMapping("/getHello")
    public String getHello(HttpServletRequest request)
    {

        String token = request.getHeader("Authorization").substring(7);
        return jwtService.getUserFormToken(token);

    }


}
