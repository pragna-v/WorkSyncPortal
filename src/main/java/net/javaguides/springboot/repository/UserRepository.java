package net.javaguides.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.springboot.model.User;

/**
 * -------------------------------------------------------
 * Project : WorkSync Portal
 * Repository : User Repository
 * Description : Handles database operations for User entity.
 * -------------------------------------------------------
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}