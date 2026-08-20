package com.microservice.user.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.microservice.user.dto.UserDto;
import com.microservice.user.entity.User;
import com.microservice.user.exception.UserNotFoundException;

@Service
public class UserService {
	
	private final List<User>users= new ArrayList<>();
	
	public UserService() {
		
		users.add(new User(1L,"Abhilash","abhi@gamil.com"));
		users.add(new User(2L,"Deepa","deepa@gamil.com"));
		users.add(new User(3L,"Narendra","nari@gamil.com"));
		
	}
	public UserDto getById(Long id) {
		User user = users.stream().filter(u->u.getId().equals(id)).findFirst().orElseThrow(()->
		                                 new UserNotFoundException("User Not Found"));
		                                
		return new UserDto(user.getId(),user.getName(),user.getEmail());
		
	}

}
