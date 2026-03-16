package com.deloitte.its.user;
 
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
//import org.springframework.cloud.openfeign.EnableFeignClients;
 
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class ItsUserServiceApplication {
 
    public static void main(String[] args) {
        SpringApplication.run(ItsUserServiceApplication.class, args);
        System.out.println("✅ User Service is running on port 8081");
    }
}