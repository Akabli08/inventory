package org.axlab.inventory.services.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axlab.inventory.constans.CacheConstants;
import org.axlab.inventory.dtos.RoleDto;
import org.axlab.inventory.mappers.RolesMapper;
import org.axlab.inventory.models.Role;
import org.axlab.inventory.repositories.RoleRepository;
import org.axlab.inventory.services.RoleService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private RoleRepository roleRepository;
    private RolesMapper rolesMapper;

    @Override
    @Cacheable(value = CacheConstants.ROLES_CACHE, key = "'" + CacheConstants.ROLES_CACHE + "'")
    public List<RoleDto> getAll() {
       log.info("Reading Roles from database..");
        final List<Role> roles = roleRepository.findAll();
        final List<RoleDto> roleDtos = rolesMapper.entitiesToDtos(roles);
        return roleDtos;
    }
}
