package com.carrental.CarRentalSystem.Repository;

import com.carrental.CarRentalSystem.entity.Car;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    @Modifying
    @Transactional
    @Query("DELETE FROM Car c WHERE c.vendor.id = :vendorId")
    void deleteByVendorId(@Param("vendorId") Long vendorId);

    // List cars by vendor ID
    List<Car> findByVendorId(Long vendorId);
}
