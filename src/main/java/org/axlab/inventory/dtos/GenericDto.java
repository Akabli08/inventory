package org.axlab.inventory.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class GenericDto {

    private LocalDateTime createdDateTime;
}
