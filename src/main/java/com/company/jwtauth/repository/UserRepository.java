package com.company.jwtauth.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.company.jwtauth.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

    Optional<User> findByUsername(String username);

}