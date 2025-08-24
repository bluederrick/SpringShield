package com.security.auth_api.Services;

import com.security.auth_api.Models.UsersApi;
import com.security.auth_api.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepo  repo ;

//    creating an object
    @Autowired
    private JWTService jwTservice;

    @Autowired
    AuthenticationManager authentication;

//  instead of configuring it in the Config class , we did it here
    private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12) ;

    public UsersApi registerUser(UsersApi usersApi){

        usersApi.setPassword(bCryptPasswordEncoder.encode(usersApi.getPassword()));
       return repo.save(usersApi);
    }


    public String verifyUser( UsersApi userAPi){
        Authentication auth = authentication.
                authenticate(new UsernamePasswordAuthenticationToken(userAPi.getUserName() , userAPi.getPassword()));

        if(auth.isAuthenticated())
            return jwTservice.generateToken(userAPi.getUserName()) ;

           return "failure" ;


    }
}
