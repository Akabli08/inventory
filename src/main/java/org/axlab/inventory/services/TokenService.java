package org.axlab.inventory.services;

import java.util.List;

public interface TokenService {

    String generateToken(String subject, List<String> authorities);

}
