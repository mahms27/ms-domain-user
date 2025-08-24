
package com.nisum.msdomainuser.adapters.out.jpa;

import com.nisum.msdomainuser.adapters.out.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface SpringDataUserRepository extends JpaRepository<UserEntity, java.util.UUID> {
    Optional<UserEntity> findByEmail(String email);
    boolean existsByEmail(String email);
}
