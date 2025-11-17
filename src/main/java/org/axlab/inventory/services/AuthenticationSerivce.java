package org.axlab.inventory.services;

import org.axlab.inventory.dtos.requests.BasicAuthRequest;
import org.axlab.inventory.dtos.responses.BasicAuthResponse;

public interface AuthenticationSerivce {
    BasicAuthResponse basicAuth(BasicAuthRequest request);
}
