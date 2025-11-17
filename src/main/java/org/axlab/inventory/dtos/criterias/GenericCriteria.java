package org.axlab.inventory.dtos.criterias;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Sort;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class GenericCriteria {

    protected int page = 0;
    protected int size = 10;
    protected String[] sortFields;
    protected Sort.Direction sortDirection;

    public Map<String, Object> getEquals() {
        Map<String, Object> equals = new HashMap<>();

        return equals;
    }
}
