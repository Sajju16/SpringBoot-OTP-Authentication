package com.example.ngp.project.Repository;

import com.example.ngp.project.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
}
