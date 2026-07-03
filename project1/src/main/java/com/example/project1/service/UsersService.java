package com.example.project1.service;


import com.example.project1.dto.Response;
import com.example.project1.entity.UserPrinciple;
import com.example.project1.entity.Users;
import com.example.project1.repository.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService implements UserDetailsService {

    public UsersService(UserRepo userrepo) {
        this.userrepo = userrepo;
    }

    private final UserRepo userrepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user= userrepo.findByusername(username);

        if(user==null){
            System.out.println("user not found");
            throw new UsernameNotFoundException("not found");
        }

        return new UserPrinciple(user);
    }

   private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(10);


    public Response register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userrepo.save(user);
        return new Response("successfully registered",200);
    }
}
