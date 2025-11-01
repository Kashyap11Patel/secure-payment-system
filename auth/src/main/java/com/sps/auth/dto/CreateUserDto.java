package com.sps.auth.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateUserDto {
    @Id
    @Size(min = 4, max = 25, message = "Username must be between 4 and 25 characters long")
    @NotBlank
    private String username;

    @Size(min = 8, max = 16, message = "Password must be between 8 and 16 characters long")
    @NotBlank
    private String password;

    @Size(min = 5, max = 50, message = "Email must be between 5 and 50 characters long")
    @NotBlank
    private String email;

    @Size(min = 10, max = 10, message = "Mobile number must be 10 digits long")
    @NotBlank
    private String mobileNumber;

    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters long")
    @NotBlank
    private String name;

}
