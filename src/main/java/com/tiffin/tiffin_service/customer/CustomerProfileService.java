package com.tiffin.tiffin_service.customer;


import com.tiffin.tiffin_service.customer.dto.CustomerProfileResponse;
import com.tiffin.tiffin_service.exception.ResourceNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class CustomerProfileService {

    private final CustomerRepository customerRepository;

    public CustomerProfileService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerProfileResponse getProfile(UserDetails userDetails) {

        Customer customer = customerRepository
                .findByEmail(userDetails.getUsername())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        return new CustomerProfileResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getRole(),
                customer.getStatus()
        );
    }
}