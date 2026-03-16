package com.deloitte.its.user.service.impl;
 
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.its.user.dto.LoginRequestDTO;
import com.deloitte.its.user.dto.LoginResponseDTO;
import com.deloitte.its.user.dto.SignupRequestDTO;
import com.deloitte.its.user.dto.SignupResponseDTO;
import com.deloitte.its.user.entity.User;
import com.deloitte.its.user.exception.DuplicateEmailException;
import com.deloitte.its.user.exception.InvalidCredentialsException;
import com.deloitte.its.user.feign.IssueServiceClient;
import com.deloitte.its.user.repo.UserRepo;
import com.deloitte.its.user.service.UserService;
 
@Service
public class UserServiceImpl implements UserService {
 
    @Autowired
    private UserRepo userRepo;
 
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private IssueServiceClient issueServiceClient;
 
    @Override
    public SignupResponseDTO signup(SignupRequestDTO request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
 
        if (userRepo.existsByEmail(normalizedEmail)) {
            throw new DuplicateEmailException("Email is already registered");
        }
 
        User toSave = User.builder()
            .email(normalizedEmail)
            .name(request.getName().trim())
            .password(request.getPassword()) // plain text (dev only)
            .profile(request.getProfile())
            .role(request.getRole())
            .build();
 
        User saved = userRepo.save(toSave);
 
        SignupResponseDTO resp = modelMapper.map(saved, SignupResponseDTO.class);
        resp.setMessage("Signup successful");
        return resp;
    }
 
    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
 
        User u = userRepo.findByEmail(normalizedEmail)
            .orElseThrow(() -> new InvalidCredentialsException("Email not registered"));
 
        if (!request.getPassword().equals(u.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }
 
        LoginResponseDTO resp = modelMapper.map(u, LoginResponseDTO.class);
        resp.setMessage("Login successful");
        return resp;
    }
 
    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
 
    @Override
    public User getUserById(Integer userId) {
        return userRepo.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
    }

    @Override
    public List<Object> getIssuesByUserId(Integer userId) {
        User user = getUserById(userId);
        return issueServiceClient.getIssuesByAssignee(user.getUserId());
    }

    @Override
    public List<Object> getIssuesByUsername(String username) {
        User user = userRepo.findByNameIgnoreCase(username)
            .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        return issueServiceClient.getIssuesByAssignee(user.getUserId());
    }
}