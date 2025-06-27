package com.kgn.dto;

import com.kgn.entities.Owner;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    private Long id;
    private String name;
    private String password;
    private Long ownerId;
}
