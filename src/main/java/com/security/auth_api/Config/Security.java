package com.security.auth_api.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity

public class Security {

@Autowired
    private UserDetailsService userDetailsService ;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable).
                authorizeHttpRequests(request ->request.requestMatchers("register" ,"login").permitAll()
                        .anyRequest().authenticated()).
                httpBasic(Customizer.withDefaults()).
               // formLogin(Customizer.withDefaults()).httpBasic(Customizer.withDefaults())
        sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();

        
            }
// this is inside the service layer and interacts with the database to receiver necessary information
@Bean
public UserDetailsService userDetailsService (){

//        USerDetailService is an interface ,so we need a class to implement it ;
//        we can also use some inbuilt implementation e.g InMemoryUserDetailManager() ;


        return null ;
}
// when you send your password and username if goes as unAuthenticatedObject which is not still unauthenticated
//    it goes to the AuthenticatedProvider which provides the serviced of checking it and return it as AuthenticatedObject
//     lets customize it  amd it can be used to connect to database


    @Bean
    public AuthenticationProvider authenticationProvider (){
//         we need to look for a class that implements AuthenticationProvider

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//        the provider need to connect to the database
//provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//we are using our own userDetailService here that was imported from another end point
provider.setUserDetailsService(userDetailsService);

        return provider ;
    }

//    Authentication manager will talk to the or calls the  AuthenticationProvider , that's the flow
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
      return   config.getAuthenticationManager();

    }
}
