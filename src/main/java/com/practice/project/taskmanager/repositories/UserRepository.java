package com.practice.project.taskmanager.repositories;

import com.practice.project.taskmanager.entities.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(@NotBlank(message = "Username is required.") @Size(min = 3, max = 50, message = "Username must be 3-50 characters.") String username);

    boolean existsByEmail(@NotBlank(message = "Email is required.") @Email(message = "Email must be valid.") String email);
}
