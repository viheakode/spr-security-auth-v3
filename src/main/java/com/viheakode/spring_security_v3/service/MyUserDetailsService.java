package com.viheakode.spring_security_v3.service;

import com.viheakode.spring_security_v3.model.User;
import com.viheakode.spring_security_v3.model.UserPrinciple;
import com.viheakode.spring_security_v3.repository.UserRepository;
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
        User user = userRepository.findByUsername(username);
        if (user == null){
            throw new RuntimeException("User Not Found");
        }
        System.out.println(user.getRole());
        return new UserPrinciple(user);
    }
}
