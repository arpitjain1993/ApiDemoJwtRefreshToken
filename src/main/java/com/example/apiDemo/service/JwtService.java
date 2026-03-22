package com.example.apiDemo.service;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;


@Service
public class JwtService {

    private static String securetKey = "645267556B58703273357638792F423F4528482B4D6251655468576D5A713474";

    public String genrateToken(String userName)
    {
        return Jwts.builder()
                .setSubject(userName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 2 ))
                .signWith(getSignInKey())
                .compact();
    }

    public String getUserFormToken(String token)
    {
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token,UserDetails userDetails)
    {
        String userName = getUserFormToken(token);
        if(userDetails.getUsername().equals(userName) &&  extractAllClaims(token).getExpiration().after(new Date(System.currentTimeMillis())))
        {
            return true;
        }
return false;
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parser()
                .verifyWith((SecretKey) getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Standard validation methods (isTokenExpired, extractClaims, etc.)
    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(securetKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
