package com.carrental.CarRentalSystem.service;

import com.carrental.CarRentalSystem.Dto.UserDTO;
import com.carrental.CarRentalSystem.Repository.UserRepository;
import com.carrental.CarRentalSystem.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void saveUser(UserDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setBlocked(false); // Default: not blocked
        user.setRole(dto.getRole());
        userRepository.save(user);
    }


}

//    public Optional<User> getUserById(Long id) {
//        return userRepository.findById(id);
//    }

//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }

//    public boolean blockUser(Long id) {
//        Optional<User> user = userRepository.findById(id);
//        if (user.isPresent()) {
//            User u = user.get();
//            u.setBlocked(true);
//            userRepository.save(u);
//            return true;
//        }
//        return false;
//    }
//
//    public boolean unblockUser(Long id) {
//        Optional<User> user = userRepository.findById(id);
//        if (user.isPresent()) {
//            User u = user.get();
//            u.setBlocked(false);
//            userRepository.save(u);
//            return true;
//        }
//        return false;
//    }}

