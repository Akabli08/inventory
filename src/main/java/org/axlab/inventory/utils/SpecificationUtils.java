package org.axlab.inventory.utils;


import jakarta.persistence.criteria.*;
import org.axlab.inventory.dtos.criterias.GenericCriteria;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.*;

public class SpecificationUtils {


    public static PageRequest getPageRequest(GenericCriteria criteria) {
        String[] defaultSortFields = {"createdDate"};
        if (criteria == null)
            return PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, defaultSortFields));
        else {
            PageRequest pageRequest;
            String[] sortFields = (criteria.getSortFields() != null && criteria.getSortFields().length > 0)
                    ? criteria.getSortFields() : defaultSortFields;
            Sort.Direction sortDirection = criteria.getSortDirection() != null ? criteria.getSortDirection() : Sort.Direction.DESC;
            Sort sort = Sort.by(sortDirection, sortFields);
            pageRequest = PageRequest.of(criteria.getPage(), criteria.getSize(), sort);

            return pageRequest;
        }
    }

    public static List<Predicate> getGenericPredicates(
            Root<?> root, CriteriaQuery<?> query,
            CriteriaBuilder criteriaBuilder,
            GenericCriteria criteria)
    {
        List<Predicate> predicates = new ArrayList<>();
        Map<String, Object> equals = criteria.getEquals();
        equals.keySet().forEach(key -> {
            Object value = equals.get(key);
            if (value instanceof LocalDateTime || value instanceof Date) {
                Expression<Integer> year = criteriaBuilder.function("year", Integer.class, root.<Date>get(key));
                Expression<Integer> month = criteriaBuilder.function("month", Integer.class, root.<Date>get(key));
                Expression<Integer> day = criteriaBuilder.function("day", Integer.class, root.<Date>get(key));
                if (value instanceof LocalDateTime) {
                    LocalDateTime date = (LocalDateTime) value;
                    predicates.add(criteriaBuilder.equal(year, date.getYear()));
                    predicates.add(criteriaBuilder.equal(month, date.getMonthValue()));
                    predicates.add(criteriaBuilder.equal(day, date.getDayOfMonth()));
                } else {
                    Date date = (Date) value;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    predicates.add(criteriaBuilder.equal(year, calendar.get(Calendar.YEAR)));
                    predicates.add(criteriaBuilder.equal(month, calendar.get(Calendar.MONTH) + 1));
                    predicates.add(criteriaBuilder.equal(day, calendar.get(Calendar.DAY_OF_MONTH)));
                }
            } else {
                if (key.contains(".")) {
                    String[] keyParts = key.split("\\.");
                    if (keyParts.length >=2) {
                        predicates.add(criteriaBuilder.equal(root.get(keyParts[0]).get(keyParts[1]), value));
                    }
                }else {
                    predicates.add(criteriaBuilder.equal(root.get(key), value));
                }
            }
        });
        return predicates;
    }
}
