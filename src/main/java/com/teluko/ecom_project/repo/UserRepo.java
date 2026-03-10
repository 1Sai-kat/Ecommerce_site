package com.teluko.ecom_project.repo;

import com.teluko.ecom_project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {

        User findByUsername(String username);
}
