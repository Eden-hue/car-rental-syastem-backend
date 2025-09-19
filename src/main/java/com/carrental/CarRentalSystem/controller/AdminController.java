package com.carrental.CarRentalSystem.controller;

import com.carrental.CarRentalSystem.Dto.AdminDTO;
import com.carrental.CarRentalSystem.Dto.UserDTO;
import com.carrental.CarRentalSystem.entity.Admin;
import com.carrental.CarRentalSystem.entity.User;
import com.carrental.CarRentalSystem.service.BookingService;
import com.carrental.CarRentalSystem.service.UserService;
import com.carrental.CarRentalSystem.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//@CrossOrigin(origins = "http://localhost:8082") // or your frontend domain

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private UserService userService;

    @Autowired
    private BookingService bookingService;


    // Get admin by ID
    @GetMapping("/{adminId}")
    public ResponseEntity<Admin> getAdminById(@PathVariable Long adminId) {
        Optional<Admin> admin = adminService.getAdminById(adminId);
        return admin.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

//    // Get all admins
//    @GetMapping
//    public ResponseEntity<List<Admin>> getAllAdmins() {
//        List<Admin> admins = adminService.getAllAdmins();
//        return ResponseEntity.ok(admins);
//    }

    // ✅ Create a new admin

    @PostMapping
    public ResponseEntity<String> createAdmin(@RequestBody AdminDTO adminDTO) {
        try {
            Admin savedAdmin = adminService.addAdmin(adminDTO);
            if (savedAdmin != null && savedAdmin.getId() != null) {
                return ResponseEntity.ok("Admin created successfully.");
            } else {
                return ResponseEntity.badRequest().body("Failed to create admin.");
            }
        } catch (Exception e) {
            e.printStackTrace(); // Optionally log this to a logger instead
            return ResponseEntity.status(500).body("An error occurred while creating the admin: " + e.getMessage());
        }
    }

    @PutMapping("/{adminId}")
    public ResponseEntity<String> updateAdmin(
            @PathVariable Long adminId,
            @RequestBody AdminDTO adminDTO) {
        try {
            Optional<Admin> updatedAdmin = adminService.updateAdmin(adminId, adminDTO);
            return updatedAdmin.isPresent()
                    ? ResponseEntity.ok("Admin updated successfully")
                    : ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error updating admin: " + e.getMessage());
        }
    }

    // Delete Admin
    @DeleteMapping("/{adminId}")
    public ResponseEntity<String> deleteAdmin(@PathVariable Long adminId) {
        try {
            boolean isDeleted = adminService.deleteAdmin(adminId);
            return isDeleted
                    ? ResponseEntity.ok("Admin deleted successfully")
                    : ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error deleting admin: " + e.getMessage());
        }
    }

    // ✅ List all users
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = adminService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    // Add new user
    @PostMapping("/users")
    public ResponseEntity<String> registerUser(@RequestBody UserDTO userRequestDTO) {
        try {
            userService.saveUser(userRequestDTO);
            return ResponseEntity.ok("User registered successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to register user: " + e.getMessage());
        }
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = adminService.getUserById(id);
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Block a user by ID
    @PutMapping("/users/{id}/block")
    public ResponseEntity<String> blockUser(@PathVariable Long id) {
        boolean success = adminService.blockUser(id);
        return success ? ResponseEntity.ok("User blocked successfully.") :
                ResponseEntity.notFound().build();

    }

    // ✅ Unblock a user by ID
    @PutMapping("/users/{id}/unblock")
    public ResponseEntity<String> unblockUser(@PathVariable Long id) {
        boolean success = adminService.unblockUser(id);
        return success ? ResponseEntity.ok("User unblocked successfully.") :
                ResponseEntity.notFound().build();

    }
    @PutMapping("/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        Optional<User> optionalUser = adminService.getUserById(id);

        if (optionalUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = optionalUser.get();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        user.setRole(userDTO.getRole());
        user.setBlocked(userDTO.isBlocked());

        adminService.saveUserEntity(user); // Save updated entity (see below)

        return ResponseEntity.ok("User updated successfully.");
    }
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        boolean success = adminService.deleteUserById(id);
        return success
                ? ResponseEntity.ok("User deleted successfully.")
                : ResponseEntity.status(500).body("Failed to delete user. It might be linked to other data.");
    }

}







