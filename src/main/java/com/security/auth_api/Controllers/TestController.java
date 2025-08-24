package com.security.auth_api.Controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/testing")
    public CsrfToken test(HttpServletRequest req){

        System.out.println("derrick is back");
        return (CsrfToken) req.getAttribute("_csrf");

    }
}
