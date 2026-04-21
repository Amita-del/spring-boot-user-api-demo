package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.UserRequestDto;
import com.user.dto.UserResponseDto;
import com.user.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController
{
	@Autowired private UserService userService;

	@PostMapping
	public  ResponseEntity<UserResponseDto> addUser(@RequestBody UserRequestDto userRequestDto)
	{
		UserResponseDto userSaved = userService.saveUser(userRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(userSaved);
	}
	
	@GetMapping
	public ResponseEntity<List<UserResponseDto>> getUsers()
	{
		List<UserResponseDto> users = userService.getList();
		return ResponseEntity.ok(users);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserResponseDto> getUser(@PathVariable long id)
	{
		UserResponseDto user = userService.getUserById(id);
		if(user == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(user);
	}
}

