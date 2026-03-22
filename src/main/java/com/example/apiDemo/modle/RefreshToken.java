package com.example.apiDemo.modle;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer uniqueId;

    private String token;

    private Date expiryDate;

    @ManyToOne
    private UserDetails userDetails;
}
