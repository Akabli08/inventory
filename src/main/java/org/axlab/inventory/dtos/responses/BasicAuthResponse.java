package org.axlab.inventory.dtos.responses;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class BasicAuthResponse extends GenericResponse{

    private String token;

}
