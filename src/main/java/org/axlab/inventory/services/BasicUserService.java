package org.axlab.inventory.services;

import org.axlab.inventory.dtos.BasicUserDto;

public interface BasicUserService {
    BasicUserDto findByUsername(String username);

    BasicUserDto save(BasicUserDto basicUserDto);
}
