package com.security.auth_api.Controllers;

import com.security.auth_api.Models.UsersApi;
import com.security.auth_api.Services.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private AuthService authService ;


    @PostMapping("/register")
    public UsersApi register(@RequestBody UsersApi usersApi ){
        return authService.registerUser(usersApi) ;
    }



    @PostMapping("/login")
    public String login(@RequestBody UsersApi usersApi){
        return authService.verifyUser(usersApi);

    }
}
