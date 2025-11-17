package org.axlab.inventory.config.cache;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.axlab.inventory.services.CacheService;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class CacheConfig {

    private CacheService cacheService;

    @PostConstruct
    public void cleanCache() {
        cacheService.cleanCache();
    }
}
