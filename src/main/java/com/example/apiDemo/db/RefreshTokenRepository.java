package com.example.apiDemo.db;

import com.example.apiDemo.modle.RefreshToken;
import com.example.apiDemo.service.RefreshTokenService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Integer> {

    RefreshToken findByToken(String token);

}
