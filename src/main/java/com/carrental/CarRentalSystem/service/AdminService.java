package com.carrental.CarRentalSystem.service;

import com.carrental.CarRentalSystem.Dto.AdminDTO;
import com.carrental.CarRentalSystem.Dto.UserDTO;
import com.carrental.CarRentalSystem.Repository.AdminRepository;
import com.carrental.CarRentalSystem.Repository.UserRepository;
import com.carrental.CarRentalSystem.Repository.VendorRepository;
import com.carrental.CarRentalSystem.entity.Admin;
import com.carrental.CarRentalSystem.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final VendorRepository vendorRepository;
    private final AdminRepository adminRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Get admin by ID
    public Optional<Admin> getAdminById(Long adminId) {
        return adminRepository.findById(adminId);
    }

    // Add new Admin
    public Admin addAdmin(AdminDTO adminDTO) {
        Admin admin = new Admin();
        admin.setUsername(adminDTO.getUsername());
        admin.setEmail(adminDTO.getEmail());
        admin.setPassword(passwordEncoder.encode(adminDTO.getPassword())); // Encode password
        admin.setBlocked(false);
        return adminRepository.save(admin);
    }

    // Update Admin
    public Optional<Admin> updateAdmin(Long adminId, AdminDTO adminDTO) {
        Optional<Admin> optionalAdmin = adminRepository.findById(adminId);
        if (optionalAdmin.isPresent()) {
            Admin admin = optionalAdmin.get();
            admin.setUsername(adminDTO.getUsername());
            admin.setEmail(adminDTO.getEmail());
            admin.setPassword(passwordEncoder.encode(adminDTO.getPassword())); // Encode updated password
            Admin updated = adminRepository.save(admin);
            return Optional.of(updated);
        }
        return Optional.empty();
    }

    // Delete Admin
    public boolean deleteAdmin(Long adminId) {
        if (adminRepository.existsById(adminId)) {
            adminRepository.deleteById(adminId);
            return true;
        }
        return false;
    }

    // Block a user by ID
    public boolean blockUser(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setBlocked(true);
            userRepository.save(user);
            return true;
        }
        return false;
    }

    // Unblock a user by ID
    public boolean unblockUser(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setBlocked(false);
            userRepository.save(user);
            return true;
        }
        return false;
    }

    // Save a new user from DTO
    public void saveUser(UserDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword())); // Encode password
        user.setBlocked(false);
        user.setRole(dto.getRole());
        userRepository.save(user);
    }

    // Get a user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Save (update) user entity
    public void saveUserEntity(User user) {
        userRepository.save(user);
    }

    // Delete user by ID
    public boolean deleteUserById(Long id) {
        try {
            if (userRepository.existsById(id)) {
                userRepository.deleteById(id);
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error deleting user: " + e.getMessage());
        }
        return false;
    }
}
