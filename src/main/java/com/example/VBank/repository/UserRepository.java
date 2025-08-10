package com.example.VBank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.VBank.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByAccNumber(String accNumber); 
}
