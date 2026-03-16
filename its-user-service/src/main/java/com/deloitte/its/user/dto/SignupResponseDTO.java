package com.deloitte.its.user.dto;
 
import com.deloitte.its.user.entity.Role;
 
import lombok.*;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignupResponseDTO {
    private Integer userId;
    private String email;
    private String name;
    private String profile;
    private Role role;
    private String message;
}