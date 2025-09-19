package com.carrental.CarRentalSystem.controller;

import com.carrental.CarRentalSystem.Dto.UserDTO;
import com.carrental.CarRentalSystem.entity.User;
import com.carrental.CarRentalSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {
    //    @PostMapping
//    public ResponseEntity<String> registerUser(@RequestBody UserDTO userRequestDTO) {
//        try {
//            userService.saveUser(userRequestDTO);
//            return ResponseEntity.ok("User registered successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body("Failed to register user: " + e.getMessage());
//        }
//    }  // <---- Make sure this method is closed here!

//    // Get user by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<User> getUserById(@PathVariable Long id) {
//        Optional<User> user = userService.getUserById(id);
//        return user.map(ResponseEntity::ok)
//                .orElseGet(() -> ResponseEntity.notFound().build());
//    }

//    // Get all users
//    @GetMapping
//    public ResponseEntity<List<User>> getAllUsers() {
//        List<User> users = userService.getAllUsers();
//        return ResponseEntity.ok(users);
//    }

//    // Block user
//    @PutMapping("/{id}/block")
//    public ResponseEntity<String> blockUser(@PathVariable Long id) {
//        boolean blocked = userService.blockUser(id);
//        return blocked
//                ? ResponseEntity.ok("User blocked successfully.")
//                : ResponseEntity.status(404).body("User not found.");
//    }
//
//    // Unblock user
//    @PutMapping("/{id}/unblock")
//    public ResponseEntity<String> unblockUser(@PathVariable Long id) {
//        boolean unblocked = userService.unblockUser(id);
//        return unblocked
//                ? ResponseEntity.ok("User unblocked successfully.")
//                : ResponseEntity.status(404).body("User not found.");
//    }
//}
}
