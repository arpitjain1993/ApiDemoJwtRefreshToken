package com.example.apiDemo.service;

import com.example.apiDemo.db.UserDetailsRepository;
import com.example.apiDemo.modle.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserDetailsRepository userDetailsRepository;

    @Override
    public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails dbUserDetails = userDetailsRepository.findByName(username);


        return User.builder()
                .username(dbUserDetails.getName())
                .password(dbUserDetails.getPassword())
                .roles(dbUserDetails.getRole())
                .build();
    }
}
