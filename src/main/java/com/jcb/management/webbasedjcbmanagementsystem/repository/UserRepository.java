package com.jcb.management.webbasedjcbmanagementsystem.repository;

import com.jcb.management.webbasedjcbmanagementsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Method to find a user by email
    User findByEmail(String email);

}
