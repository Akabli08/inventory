package org.axlab.inventory.config.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "si.security.rsa")
public record RsaKeysConfig(String publicKey, String privateKey) {
}
