package net.javaguides.springboot.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import net.javaguides.springboot.dto.UserRegistrationDto;
import net.javaguides.springboot.model.User;

/**
 * Service interface for user registration and authentication.
 * Project: WorkSync Portal
 */
public interface UserService extends UserDetailsService {

    User save(UserRegistrationDto registrationDto);

}