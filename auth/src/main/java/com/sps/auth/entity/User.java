package com.sps.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data @Entity @NoArgsConstructor @AllArgsConstructor @Table(name = "sps_users")
public class User {
    @Id
    @Column(length = 25)
    private String username;

    @Column(length = 50)
    private String name;

    @Column(length = 150, nullable = false)
    private String password;

    @Column(length = 50, nullable = false)
    private String email;

    @Column(length = 10, nullable = false)
    private String mobileNumber;

    private LocalDateTime createdAt;
}
