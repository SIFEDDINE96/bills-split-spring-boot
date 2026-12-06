package com.sifeware.billsSplit.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sifeware.billsSplit.model.User;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
