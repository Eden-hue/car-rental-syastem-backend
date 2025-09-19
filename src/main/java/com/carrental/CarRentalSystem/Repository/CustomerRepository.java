package com.carrental.CarRentalSystem.Repository;

import com.carrental.CarRentalSystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
