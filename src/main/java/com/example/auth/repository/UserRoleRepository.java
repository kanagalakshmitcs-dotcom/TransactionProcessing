package com.example.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.auth.entity.UserRoleId;
import com.example.auth.entity.UserRoles;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRoles, UserRoleId> {

}
