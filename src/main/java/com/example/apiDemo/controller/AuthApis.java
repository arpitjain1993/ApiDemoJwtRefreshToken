package com.example.apiDemo.controller;

import com.example.apiDemo.db.RefreshTokenRepository;
import com.example.apiDemo.db.UserDetailsRepository;
import com.example.apiDemo.modle.RefreshToken;
import com.example.apiDemo.modle.UserDetails;
import com.example.apiDemo.service.JwtService;
import com.example.apiDemo.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthApis {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    UserDetailsRepository userDetailsRepository;
    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    PasswordEncoder passwordEncoder;



    @PostMapping("/addUser")
    public HttpStatus addUser(@RequestBody UserDetails userDetails)
    {

        String encode = passwordEncoder.encode(userDetails.getPassword());
        userDetails.setPassword(encode);

        UserDetails save = userDetailsRepository.save(userDetails);
        return HttpStatus.OK;


    }

    @PostMapping("/login")
    public ResponseToken login(@RequestBody UserDetails userDetails)
    {
        System.out.println("inside Method");
        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userDetails.getName(), userDetails.getPassword()));

        String accesstoken = jwtService.genrateToken(userDetails.getName());

        RefreshToken refreshToken = refreshTokenService.createRefreshToken(userDetailsRepository.findByName(userDetails.getName()));
        ResponseToken responseToken = new ResponseToken();
        responseToken.setAccessToken(accesstoken);
        responseToken.setRefreshToken(refreshToken.getToken());
        return responseToken;
    }

    @PostMapping("refreshToken")
        public ResponseToken refreshToken(@RequestBody String token)
        {
            RefreshToken refreshToken = refreshTokenRepository.findByToken(token);

            refreshTokenService.verifyExpiration(refreshToken);
            String accessToken = jwtService.genrateToken(refreshToken.getUserDetails().getName());
           return  new ResponseToken(accessToken);
        }

}
