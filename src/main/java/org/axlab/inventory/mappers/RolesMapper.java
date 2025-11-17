package org.axlab.inventory.mappers;

import org.axlab.inventory.dtos.RoleDto;
import org.axlab.inventory.models.Role;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface RolesMapper {

    RoleDto entityToDto(Role role);

    List<RoleDto> entitiesToDtos(List<Role> roles);
}
