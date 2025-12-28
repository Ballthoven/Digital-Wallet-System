package com.example.Digital.Wallet.System.service;

import com.example.Digital.Wallet.System.model.User;
import com.example.Digital.Wallet.System.repository.UserRepository;
import com.example.Digital.Wallet.System.security.UserDetailsImplementation;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImplementation implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found lmao: " + username));
        return UserDetailsImplementation.build(user);
    }
}
