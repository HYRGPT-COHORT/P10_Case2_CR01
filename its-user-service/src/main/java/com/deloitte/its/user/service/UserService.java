package com.deloitte.its.user.service;
 
import com.deloitte.its.user.dto.LoginRequestDTO;
import com.deloitte.its.user.dto.LoginResponseDTO;
import com.deloitte.its.user.dto.SignupRequestDTO;
import com.deloitte.its.user.dto.SignupResponseDTO;
import com.deloitte.its.user.entity.User;
 
import java.util.List;
 
public interface UserService {
    SignupResponseDTO signup(SignupRequestDTO request);
    LoginResponseDTO login(LoginRequestDTO request);
 
    List<User> getAllUsers();
    User getUserById(Integer userId);
    List<Object> getIssuesByUserId(Integer userId);
    List<Object> getIssuesByUsername(String username);
}  