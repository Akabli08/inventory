package org.axlab.inventory.mappers;

import org.axlab.inventory.dtos.BasicUserDto;
import org.axlab.inventory.models.BasicUser;
import org.mapstruct.Mapper;

@Mapper
public interface BasicUserMapper {


    BasicUserDto entityToDyo(BasicUser entity);

    BasicUser dtoToEntity(BasicUserDto dto);
}
