package org.axlab.inventory.services.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axlab.inventory.services.CacheService;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class CacheServiceImpl implements CacheService {

    private CacheManager cacheManager;

    @Override
    public void cleanCache() {
        cacheManager.getCacheNames()
                .forEach(cacheName -> {
                    log.info("Clean : " + cacheName);
                    cacheManager.getCache(cacheName).clear();
                });
    }
}
