package org.axlab.inventory.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(
    name = "basic_user",
    schema = "inventory",
    indexes = {
        @Index(name = "idx_basic_user_username", columnList = "username")
    }
)
@Getter
@Setter
public class BasicUser extends GenericModel {

    @Id
    private String id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "basic_auth_user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id"),
        schema = "inventory"
    )
    private List<Role> roles;
}
