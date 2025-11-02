package com.pblgllgs.daodto.presentation.controller;
/*
 *
 * @author pblgl
 * Created on 06-05-2024
 *
 */

import com.pblgllgs.daodto.presentation.dto.UserDto;
import com.pblgllgs.daodto.service.interfaces.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    public final IUserService userService;

    @GetMapping
    public ResponseEntity<List<UserDto>> findAllUsers(){
        return null;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> findById(@PathVariable("userId") long userId){
        return new ResponseEntity<>(userService.findUserById(userId), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        return new ResponseEntity<>(userService.addUser(userDto), HttpStatus.CREATED);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@PathVariable("userId") long userId ,@RequestBody UserDto userDto){
        return new ResponseEntity<>(userService.updateUser(userDto, userId),HttpStatus.OK);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable("userId") long  userId){
        userService.deleteUser(userId);
        try {
            String responseMessage = userService.deleteUser(userId);
            return new ResponseEntity<>(responseMessage, HttpStatus.OK);
        }catch (Exception ex){
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
