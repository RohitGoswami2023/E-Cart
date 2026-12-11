package com.ecommerce.project.util;

/**
 * Authentication Security Context Utility Component
 *
 * Why & Where it is used:
 *   Convenience utility component that inspects Spring Security's SecurityContextHolder and resolves
 *   the current authenticated caller's database User entity, user ID, or email address.
 *
 * Imports & Key Dependencies:
 *   - Domain Models: User.
 *   - Repositories: UserRepository.
 *   - Spring Security: SecurityContextHolder, Authentication.
 *
 * Exports & Consumers:
 *   - AddressController, CartController, OrderController, CartServiceImpl, ProductServiceImpl.
 *
 * Project Impact:
 *   Prevents trusting client-supplied user IDs by always deriving the active account from the validated JWT context.
 */

import com.ecommerce.project.model.User;
import com.ecommerce.project.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class AuthUtil {

    @Autowired
    UserRepository userRepository;

    public String loggedInEmail(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUserName(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with username: " + authentication.getName()));

        return user.getEmail();
    }

    public Long loggedInUserId(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUserName(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with username: " + authentication.getName()));

        return user.getUserId();
    }

    public User loggedInUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        User user = userRepository.findByUserName(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with username: " + authentication.getName()));
        return user;

    }


}