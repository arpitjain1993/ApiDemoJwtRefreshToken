package com.example.apiDemo.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseToken {
    String accessToken;
    String refreshToken;

    public ResponseToken(String accessToken) {
        this.accessToken = accessToken;
    }

}
