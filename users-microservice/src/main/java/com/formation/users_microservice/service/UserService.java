package com.formation.users_microservice.service;

import java.util.List;

import com.formation.users_microservice.entites.Role;
import com.formation.users_microservice.entites.User;
import com.formation.users_microservice.service.register.RegistrationRequest;

public interface UserService {

    User saveUser(User user);
    User findUserByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
    List<User> findAllUsers();
    User registerUser(RegistrationRequest request);
    public void sendEmailUser(User u, String code);
    public User validateToken(String code);

}
