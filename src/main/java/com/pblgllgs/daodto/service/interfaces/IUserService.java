package com.pblgllgs.daodto.service.interfaces;

import com.pblgllgs.daodto.presentation.dto.UserDto;

import java.util.List;

public interface IUserService {

    List<UserDto> findAllUsers();
    UserDto findUserById(Long id);
    UserDto addUser(UserDto userDto);
    UserDto updateUser(UserDto userDto, Long id);
    String deleteUser(Long id);

}
