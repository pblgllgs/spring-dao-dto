package com.pblgllgs.daodto.service.implementation;
/*
 *
 * @author pblgl
 * Created on 06-05-2024
 *
 */

import com.pblgllgs.daodto.persistence.dao.interfaces.IUserDAO;
import com.pblgllgs.daodto.persistence.entity.User;
import com.pblgllgs.daodto.presentation.dto.UserDto;
import com.pblgllgs.daodto.service.interfaces.IUserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final IUserDAO iUserDAO;
    ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<UserDto> findAllUsers() {
        return this.iUserDAO.getUsers().stream().map(
                user -> modelMapper.map(user, UserDto.class)
        ).toList();
    }

    @Override
    public UserDto findUserById(Long id) {
        User user = iUserDAO.findUserById(id).orElseThrow(() -> new RuntimeException("NOT_FOUND"));
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto addUser(UserDto userDto) {
        User user = modelMapper.map(userDto, User.class);
        iUserDAO.saveUser(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto updateUser(UserDto userDto, Long id) {
        Optional<User> user = iUserDAO.findUserById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("NOT_FOUND");
        }
        User userDb = user.get();
        userDb.setAge(userDto.getAge());
        userDb.setName(userDto.getName());
        userDb.setLastName(userDto.getLastName());
        userDb.setEmail(userDto.getEmail());
        iUserDAO.updateUser(userDb);
        return modelMapper.map(userDb, UserDto.class);
    }

    @Override
    public String deleteUser(Long id) {
        Optional<User> user = iUserDAO.findUserById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("NOT_FOUND");
        }
        iUserDAO.deleteUser(user.get());
        return "User deleted";
    }
}
