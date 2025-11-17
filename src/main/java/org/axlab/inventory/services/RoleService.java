package org.axlab.inventory.services;

import org.axlab.inventory.constans.CacheConstants;
import org.axlab.inventory.dtos.RoleDto;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

public interface RoleService {
    @Cacheable(value = CacheConstants.ROLES_CACHE, key = CacheConstants.ROLES_CACHE)
    List<RoleDto> getAll();
}
