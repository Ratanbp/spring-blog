package com.programming.techie.ngspringblog.service;

import com.programming.techie.ngspringblog.model.User;
import com.programming.techie.ngspringblog.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
@Slf4j
public class UserDetailsServiceImpl implements UserDetailsService {

//    @Autowired
//    private UserRepository userRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        User user = userRepository.findByUserName(username)
//                .orElseThrow(()-> new UsernameNotFoundException("No user found" +username) );
//        return new org.springframework.security.core.userdetails.User(user.getUsername(),
//                user.getPassword(),
//                true, true, true, true,
//                getAuthorities("ROLE_USER")); //basic authority
//    }
//
//    private Collection<? extends GrantedAuthority> getAuthorities(String role_user) {
//        return Collections.singletonList(new SimpleGrantedAuthority(role_user));
//    }

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username).orElseThrow( () ->
                new UsernameNotFoundException("No user found " + username) );
        //log.info("logger -------- user.toString() --------- " +user.toString());
        //log.info("logger -------- Username --------- " +user.getUserName() + ", Password ------- " +user.getPassword());
        return new org.springframework.security.core.userdetails.User(user.getUserName(),
                user.getPassword(),
                true, true, true, true,
                getAuthorities("ROLE_USER"));
    }

    private Collection<? extends GrantedAuthority> getAuthorities(String role_user) {
        return Collections.singletonList(new SimpleGrantedAuthority(role_user));
    }
}
