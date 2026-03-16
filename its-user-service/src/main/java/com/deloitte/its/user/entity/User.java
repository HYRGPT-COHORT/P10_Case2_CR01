package com.deloitte.its.user.entity;
 
import jakarta.persistence.*;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import com.fasterxml.jackson.annotation.JsonIgnore;
 
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
    name = "users",
    uniqueConstraints = @UniqueConstraint(name = "uk_users_email", columnNames = "email")
)
public class User {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;
 
    @Column(nullable = false, length = 255)
    private String email;
 
    @Column(nullable = false, length = 255)
    private String name;
 
    @Column(nullable = false, length = 255)
    @JsonIgnore
    private String password; // BCrypt hash
 
    @Column(length = 255)
    private String profile;
 
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;
}