package org.axlab.inventory.dtos.responses;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GenericResponse {

    private String code = "200";
    private boolean error;
    private String message;
    private String description;
}
