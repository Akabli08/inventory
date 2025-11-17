package org.axlab.inventory.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BasicUserDto {

    private String username;
    private String password;

    private List<RoleDto> roles;
}
