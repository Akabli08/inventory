package org.axlab.inventory.repositories.specifications;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.AllArgsConstructor;
import org.axlab.inventory.dtos.criterias.GenericCriteria;
import org.axlab.inventory.models.BasicUser;
import org.axlab.inventory.models.Flight;
import org.axlab.inventory.utils.SpecificationUtils;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

@AllArgsConstructor
public class BasicUserSpecification implements Specification<BasicUser> {

    private GenericCriteria criteria;

    @Override
    public Predicate toPredicate(Root<BasicUser> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
        final List<Predicate> predicates = SpecificationUtils.getGenericPredicates(root, query, criteriaBuilder, criteria);
        Predicate[] predicatesArray = new Predicate[predicates.size()];
        return criteriaBuilder.and(predicates.toArray(predicatesArray));
    }
}
