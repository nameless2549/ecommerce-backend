package com.example.ecommerce.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {

    @NotBlank(message = "E-mail boş ola bilməz")
    @Email(message = "Düzgün e-mail formatı daxil edin")
    private String email;

    @NotBlank(message = "Şifrə boş ola bilməz")
    @Size(min = 6, message = "Şifrə minimum 6 simvoldan ibarət olmalıdır")
    private String password;

    @NotBlank(message = "Ad boş ola bilməz")
    private String firstName;

    private String lastName;
}
