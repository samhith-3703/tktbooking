package com.sat.tmf.tkt.tktbooking.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sat.tmf.tkt.tktbooking.dto.CreateUserDTO;
import com.sat.tmf.tkt.tktbooking.entity.User;
import com.sat.tmf.tkt.tktbooking.repo.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    // REGISTER USER
    public User registerNewUser(CreateUserDTO user) {
        User userEntity = new User();
        userEntity.setFirstName(user.getFirstName());
        userEntity.setLastName(user.getLastName());
        userEntity.setEmail(user.getEmail());
        userEntity.setPhNo(user.getPhNo());
        userEntity.setPassword(user.getPassword());

        return userRepo.save(userEntity);   // Save only once
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // SEARCH USERS BY NAME (Controller uses this)
    public List<User> searchUsers(String name) {
        return userRepo.searchByFirstName(name);
    }

    // GET USER BY ID
    public User getUserById(String firstName) {
        return ((Object) userRepo.findAll()).orElse(null);
    }

    // FIND BY FIRST NAME
    public List<User> getUserByFirstName(String firstName) {
        return userRepo.findByFirstName(firstName);
    }
}
