package com.security.auth_api.Repo;

import com.security.auth_api.Models.UsersApi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//package com.security.auth_api.Repo;



@Repository
public interface UserRepo extends JpaRepository<UsersApi, Integer> {


    UsersApi findByUserName(String userName);
}
