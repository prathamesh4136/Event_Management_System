package com.example.Event_Management_System.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Event_Management_System.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}