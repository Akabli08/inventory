package org.axlab.inventory.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "role",
        schema = "inventory"
)
@Getter
@Setter
public class Role extends GenericModel {

    @Id
    private String id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    private String description;
}
