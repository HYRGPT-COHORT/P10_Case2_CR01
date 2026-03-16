package com.deloitte.its.user.dto;
 
import jakarta.validation.constraints.*;
import lombok.*;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequestDTO {
 
    @Email @NotBlank @Size(max = 255)
    private String email;
 
    @NotBlank @Size(max = 255)
    private String password;
}