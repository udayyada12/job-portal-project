package com.jobportal.service;

import com.jobportal.entity.User;
import com.jobportal.entity.Role;
import java.util.List;

public interface UserService {
    User saveUser(User user);
    User findByEmail(String email);
    User findById(Long id);
    List<User> findAllUsers();
    List<User> findByRole(Role role);
    void deleteUser(Long id);
}
