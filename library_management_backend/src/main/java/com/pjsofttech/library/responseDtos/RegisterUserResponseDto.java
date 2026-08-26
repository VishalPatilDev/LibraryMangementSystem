package com.pjsofttech.library.responseDtos;

import com.pjsofttech.library.model.Role;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class RegisterUserResponseDto {
    private Long id;
    private String name;
    private String email;
    private LocalDate dateOfBirth;
    private Role role;
    private LocalDate createdAt;
    private boolean active;

}
