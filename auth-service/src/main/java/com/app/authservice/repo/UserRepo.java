package com.app.authservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.authservice.model.AppUser;

public interface UserRepo extends JpaRepository<AppUser, Long> {
    AppUser findByUsername(String username);
}
