package com.subrat.transactionmanager.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.subrat.transactionmanager.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // ✅ REQUIRED FOR REGISTER
    boolean existsByEmail(String email);

    // ✅ REQUIRED FOR LOGIN (UserDetails / Auth)
    Optional<User> findByEmail(String email);
}
