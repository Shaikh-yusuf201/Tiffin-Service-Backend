
package com.tiffin.tiffin_service.customer.address;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerAddressRepository
        extends JpaRepository<CustomerAddress, Long> {

    // Get all addresses belonging to a customer
    List<CustomerAddress> findByUserId(Long userId);

    // Find a particular address belonging to a customer
    Optional<CustomerAddress> findByIdAndUserId(
            Long id,
            Long userId
    );

    // Find the default address of a customer
    Optional<CustomerAddress> findByUserIdAndIsDefaultTrue(
            Long userId
    );

    // Check whether a customer already has addresses
    boolean existsByUserId(Long userId);
}
