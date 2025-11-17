package org.axlab.inventory.repositories;

import org.axlab.inventory.models.BasicUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BasicUserRepository extends JpaRepository<BasicUser, String> {

    Optional<BasicUser> findByUsername(String username);

    boolean existsByUsername(String username);
}
