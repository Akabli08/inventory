package org.axlab.inventory.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleDto extends GenericDto {

    private String id;

    private String name;

    private String description;
}
