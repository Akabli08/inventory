package org.axlab.inventory.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class PageDto<T> {

    List<T> data;
    private int pageSize;
    private long totalElements;
}
