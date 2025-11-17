package org.axlab.inventory.services;

import org.axlab.inventory.dtos.BasicUserDto;
import org.axlab.inventory.dtos.PageDto;
import org.axlab.inventory.dtos.criterias.GenericCriteria;

public interface BasicUserService {
    BasicUserDto findByUsername(String username);

    PageDto<BasicUserDto> getAllByCriteria(GenericCriteria criteria);

    BasicUserDto save(BasicUserDto basicUserDto);
}
