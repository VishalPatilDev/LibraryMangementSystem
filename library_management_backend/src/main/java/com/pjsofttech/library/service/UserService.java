package com.pjsofttech.library.service;

import com.pjsofttech.library.model.Role;
import com.pjsofttech.library.model.User;
import com.pjsofttech.library.repository.UserRespository;
import com.pjsofttech.library.requestDtos.RegisterUserRequestDto;
import com.pjsofttech.library.responseDtos.RegisterUserResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRespository userRespository;

    //Helper Methods
    private static User userReqDto_to_User(RegisterUserRequestDto registerUserRequestDto){
        return User.builder()
                .name(registerUserRequestDto.getName())
                .email(registerUserRequestDto.getEmail())
                .password(registerUserRequestDto.getPassword())
                .createdAt(registerUserRequestDto.getCreatedAt())
                .role(Role.MEMBER)
                .active(registerUserRequestDto.isActive())
                .build();
    }
    private static RegisterUserResponseDto user_to_userResponseDto(User user){
        return RegisterUserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .role(user.getRole())
                .active(user.isActive())
                .build();
    }
    private static List<RegisterUserResponseDto> listOfUsersToListOfResponseUsers(List<User> users){
        return users.stream()
                .map(user->RegisterUserResponseDto.builder()
                        .id(user.getId())
                        .name(user.getName())
                        .email(user.getEmail())
                        .createdAt(user.getCreatedAt())
                        .role(user.getRole())
                        .active(user.isActive())
                        .build()
                ).toList();
    }

    //Actual Methods
    public RegisterUserResponseDto register(RegisterUserRequestDto registerUserRequestDto) {
        User user = userReqDto_to_User(registerUserRequestDto);
        userRespository.save(user);
        return user_to_userResponseDto(user);
    }


    public List<RegisterUserResponseDto> fetchUsers() {
        return listOfUsersToListOfResponseUsers(userRespository.findAll());
    }

    public RegisterUserResponseDto fetchUserById(Long id) {
        User user = userRespository.findById(id).orElseThrow(()->new RuntimeException("User Not Found"));
        return user_to_userResponseDto(user);
    }

    public RegisterUserResponseDto updateUserById(Long id,RegisterUserRequestDto registerUserRequestDto) {
        User user = userReqDto_to_User(registerUserRequestDto);
        userRespository.save(user);
        return user_to_userResponseDto(user);
    }
    public String deleteUser(Long id){
        userRespository.deleteById(id);
        return "User with ID : "+id+" Successfully Deleted !";
    }
}
