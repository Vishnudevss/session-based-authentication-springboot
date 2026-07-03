package com.example.project1.controller;

import com.example.project1.dto.Response;
import com.example.project1.entity.Users;
import com.example.project1.service.Authservice;
import com.example.project1.service.UsersService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserAuthController {

    private final Authservice  authservice;
    private final UsersService userservice;

    public UserAuthController(UsersService userservice, Authservice authservice) {
        this.userservice = userservice;
        this.authservice = authservice;
    }


    @PostMapping("/register")
    public Response userRegistration(@RequestBody Users user){
        return userservice.register(user);
    }

    @PostMapping("/login")
    public Response userLogin(@RequestBody Users user,
                              HttpServletRequest request,
                              HttpServletResponse response
                             ){
        return authservice.verify(user,request,response);
    }




}


