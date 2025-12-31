package com.nexora.admin.repository;

import com.nexora.admin.entity.MallAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MallAdminRepository extends JpaRepository<MallAdmin, Long> {
    Optional<MallAdmin> findByUsername(String username);
    Optional<MallAdmin> findByEmail(String email);
}
