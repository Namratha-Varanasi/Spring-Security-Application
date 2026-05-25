package com.example.spring_security_application.service;

import com.example.spring_security_application.model.UserList;
import com.example.spring_security_application.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserList user = userRepository.findUserByUsername(username);
        if(user == null)
        {
            System.out.println("User no found " + username);
            throw new UsernameNotFoundException("User no found " + username);
        }
        return new UserPrincipal(user);
    }
}
