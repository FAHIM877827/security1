package com.example.security1.Service;

import com.example.security1.Model.MyUserPrinciple;
import com.example.security1.Model.User;
import com.example.security1.Repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyuserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepo.findByName(username);

        if (user == null) {
            throw new UsernameNotFoundException("Username not found");
        }

        return new MyUserPrinciple(user);
    }
}