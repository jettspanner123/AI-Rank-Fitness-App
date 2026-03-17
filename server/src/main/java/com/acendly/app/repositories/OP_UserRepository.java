package com.acendly.app.repositories;

import com.acendly.app.entities.users.OP_UserEntityTBL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OP_UserRepository extends JpaRepository<OP_UserEntityTBL, UUID> {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    java.util.Optional<OP_UserEntityTBL> findByEmail(String email);
    java.util.Optional<OP_UserEntityTBL> findByEmailIgnoreCaseOrUsername(String email, String username);
}
