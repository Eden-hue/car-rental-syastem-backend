package com.carrental.CarRentalSystem.Repository;

import com.carrental.CarRentalSystem.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
}
