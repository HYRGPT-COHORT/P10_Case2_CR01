package com.deloitte.its.user.dto;
 
import com.deloitte.its.user.entity.Role;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignupRequestDTO {
 
    @Email @NotBlank @Size(max = 255)
    private String email;
 
    @NotBlank @Size(max = 255)
    private String name;
 
    @NotBlank @Size(min = 8, max = 255)
    private String password;
 
    @Size(max = 255)
    private String profile;
 
//    @NotNull
//    private Role role;
    @NotNull
    @Schema(example = "ASSIGNEE", description = "User role: PROJECTOWNER or ASSIGNEE")
    private Role role;
}