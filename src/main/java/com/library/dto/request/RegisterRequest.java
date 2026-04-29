package com.library.dto.request;

import com.library.entity.Role;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank private String username;
    @Email    private String email;
    @NotBlank @Size(min = 6) private String password;
    private Role role;
}