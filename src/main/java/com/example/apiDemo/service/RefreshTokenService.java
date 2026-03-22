package com.example.apiDemo.service;

import com.example.apiDemo.db.RefreshTokenRepository;
import com.example.apiDemo.modle.RefreshToken;
import com.example.apiDemo.modle.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    RefreshTokenRepository repository;

    public RefreshToken createRefreshToken(UserDetails user){

        RefreshToken token=new RefreshToken();

        token.setUserDetails(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(
                new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24));

        return repository.save(token);
    }

    public RefreshToken verifyExpiration(RefreshToken token){

        if(token.getExpiryDate().before(new Date(System.currentTimeMillis()))){

            repository.delete(token);
            throw new RuntimeException("Refresh token expired");
        }

        return token;
    }



}
