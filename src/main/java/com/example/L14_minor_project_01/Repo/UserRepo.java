package com.example.L14_minor_project_01.Repo;

import com.example.L14_minor_project_01.Entity.Role;
import com.example.L14_minor_project_01.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {
    List<User> findByRole(Role role);
    User findByEmail(String email);
}
