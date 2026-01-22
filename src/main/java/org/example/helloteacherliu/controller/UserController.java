package org.example.helloteacherliu.controller;

import org.example.helloteacherliu.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @GetMapping("user/{id}")
    public String getUserById(@PathVariable int id){
        System.out.println("getUserById");
        return "getUserById";
    }
    @PostMapping("user")
    public String save(User user){return "save user";}
    @PutMapping("user")
    public String update(User user){return "update user";}
    @DeleteMapping("user/{id}")
    public String deleteUserById(@PathVariable int id){
        System.out.println("deleteUserById");
        return "delete user";
    }
}
