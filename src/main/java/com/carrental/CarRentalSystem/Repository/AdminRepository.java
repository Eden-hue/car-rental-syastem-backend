package com.carrental.CarRentalSystem.Repository;

import com.carrental.CarRentalSystem.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin,Long> {
}
