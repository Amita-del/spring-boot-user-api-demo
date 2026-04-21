package com.user.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.UserRequestDto;
import com.user.dto.UserResponseDto;
import com.user.entity.User;
import com.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService 
{
	@Autowired  private UserRepository userRepository;

	public UserResponseDto saveUser(UserRequestDto userRequestDto) 
	{
		User user = toEntity(userRequestDto);
		UserResponseDto response = toDto(userRepository.save(user));
		return response;
	}
	
	public User toEntity(UserRequestDto requestDto)
	{
		User user = new User();
		user.setName(requestDto.getName());
		user.setEmail(requestDto.getEmail());
		user.setPassword(requestDto.getPassword());
		return user;
	}
	public UserResponseDto toDto(User user)
	{
		UserResponseDto responseDto = new UserResponseDto();
		responseDto.setId(user.getId());
		responseDto.setEmail(user.getEmail());
		responseDto.setName(user.getName());
		return responseDto;
	}

	public List<UserResponseDto> getList() 
	{
		List<User> users = userRepository.findAll();
		/*List<UserResponseDto> userList = new ArrayList<>();
		for(User user: users)
		{
			userList.add(toDto(user));
		}*/
		List<UserResponseDto> userList = users.stream().
				map(user->toDto(user)).
				collect(Collectors.toList());
		return userList;
	}

	public UserResponseDto getUserById(long id) 
	{
		User u = userRepository.findById(id).orElse(null);
		if(u == null)
			return null;
		return toDto(u);
	}
}

