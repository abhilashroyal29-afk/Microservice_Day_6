package com.microservice.order.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.microservice.order.dto.UserDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserClient {

    private final RestClient restClient;

    public UserDto getUserById(Long id) {
    	try {
    		
    	

        return restClient.get()
                .uri("/api/users/{id}", id)
                .retrieve()
                .body(UserDto.class);
    	} catch (Exception e) {
    		throw new RuntimeException("User Service Unavailable");
    	}
    }
}
