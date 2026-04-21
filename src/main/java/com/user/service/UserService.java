package com.user.service;

import java.util.List;

import com.user.dto.UserRequestDto;
import com.user.dto.UserResponseDto;

public interface UserService
{
   UserResponseDto saveUser(UserRequestDto userRequestDto);
   
   List<UserResponseDto> getList();

   UserResponseDto getUserById(long id);

}

