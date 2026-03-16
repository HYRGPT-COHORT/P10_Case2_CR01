package com.deloitte.its.project.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class UserServiceRestClient {

    private final RestTemplate restTemplate;
    private final String userServiceUrl;

    public UserServiceRestClient(
            RestTemplate restTemplate,
            @Value("${user.service.url:http://localhost:8081}") String userServiceUrl) {
        this.restTemplate = restTemplate;
        this.userServiceUrl = userServiceUrl;
    }

    public Map<String, Object> getUserById(Integer userId) {
        return restTemplate.getForObject(
                userServiceUrl + "/api/users/{userId}",
                Map.class,
                userId
        );
    }
}