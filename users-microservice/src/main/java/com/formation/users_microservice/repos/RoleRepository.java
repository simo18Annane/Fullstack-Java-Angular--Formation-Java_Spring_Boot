package com.formation.users_microservice.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.formation.users_microservice.entites.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findByRole(String role);

}
