package com.example.ecommerce.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "E-mail boş ola bilməz")
    @Email(message = "Düzgün e-mail formatı daxil edin")
    private String email;

    @NotBlank(message = "Şifrə boş ola bilməz")
    private String password;
}
