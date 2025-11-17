package org.axlab.inventory.repositories;

import org.axlab.inventory.models.BasicUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BasicUserRepository extends JpaRepository<BasicUser, String>, JpaSpecificationExecutor<BasicUser> {

    Optional<BasicUser> findByUsername(String username);

}
