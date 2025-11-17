package org.axlab.inventory.mappers;

import org.axlab.inventory.dtos.BasicUserDto;
import org.axlab.inventory.models.BasicUser;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface BasicUserMapper {

    BasicUserDto entityToDyo(BasicUser entity);

    BasicUser dtoToEntity(BasicUserDto dto);

    List<BasicUserDto> entitiesToDtos(List<BasicUser> entities);
}
