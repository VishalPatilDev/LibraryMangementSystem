package com.pjsofttech.library.controller;

import com.pjsofttech.library.requestDtos.RegisterUserRequestDto;
import com.pjsofttech.library.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pjsofttech/library/user")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping()
    public ResponseEntity<?> fetchAllUsers(){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.fetchUsers());
    }

    @GetMapping("{id}")
    public ResponseEntity<?> fetchUserById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.fetchUserById(id));
    }

    @PutMapping("{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody RegisterUserRequestDto registerUserRequestDto){
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.updateUserById(id,registerUserRequestDto));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.deleteUser(id));
    }
}
