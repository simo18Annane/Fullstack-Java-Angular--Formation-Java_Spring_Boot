package com.formation.users_microservice.restControllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.formation.users_microservice.entites.User;
import com.formation.users_microservice.service.UserService;
import com.formation.users_microservice.service.register.RegistrationRequest;

@RestController
@CrossOrigin(origins = "*") //toutes les sources sont permises
public class UserRESTController {

    @Autowired
    UserService userService;

    //@RequestMapping(path = "all", method = RequestMethod.GET)
    @GetMapping("all")
    public List<User> getAllUsers() {
        return userService.findAllUsers();
    }

    @PostMapping("/register")
    public User register(@RequestBody RegistrationRequest request) {
        return userService.registerUser(request);
    }

    @GetMapping("/verifyEmail/{token}")
    public User verifyEmail(@PathVariable("token") String token) {
        return userService.validateToken(token);
    }

}
