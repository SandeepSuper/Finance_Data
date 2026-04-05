package com.zorvyn.finance.dto;

import com.zorvyn.finance.entity.Role;
import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private boolean active;
}
