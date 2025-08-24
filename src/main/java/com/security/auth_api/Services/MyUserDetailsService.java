package com.security.auth_api.Services;

import com.security.auth_api.Models.UserDetailsImpl;
import com.security.auth_api.Models.UsersApi;
import com.security.auth_api.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class MyUserDetailsService implements UserDetailsService {
//    we want to connect the userRepo , the service with connect to the database ;
    @Autowired
    private UserRepo userRepo ;


    // service layer needs to connect to the database
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        From where are we loading the user from
        UsersApi user = userRepo.findByUserName(username);
        if(user == null){
            throw new UsernameNotFoundException("user not found ");
        }
//         remember we need return the USerDetails and it is an interface
        return new UserDetailsImpl(user);
    }
}
