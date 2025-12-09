package com.blogApplication.Service;

import java.util.List;
//import org.springframework.stereotype.Service;
import com.blogApplication.Payload.UserDto;


public interface UserService {

    UserDto createUser(UserDto userDto);

    UserDto updateUser(UserDto userDto, int userId);

    UserDto getUserById(int userId);

    List <UserDto> getAllUsers();

    void deleteUser(int userId);
}
