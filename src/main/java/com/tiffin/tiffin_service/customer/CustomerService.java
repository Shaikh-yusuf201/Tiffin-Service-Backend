package com.tiffin.tiffin_service.customer;


import com.tiffin.tiffin_service.customer.dto.CustomerRegistrationRequest;
import com.tiffin.tiffin_service.customer.dto.CustomerResponse;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public CustomerService(
            CustomerRepository customerRepository,
            BCryptPasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public CustomerResponse registerCustomer(
            CustomerRegistrationRequest request) {

        String phone = request.phone().trim();
        String email = request.email() == null
                || request.email().isBlank()
                ? null
                : request.email().trim().toLowerCase();

        if (customerRepository.existsByPhone(phone)) {
            throw new IllegalArgumentException(
                    "Phone number is already registered");
        }

        if (email != null && customerRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email is already registered");
        }

        Customer customer = new Customer();

        customer.setName(request.name().trim());
        customer.setPhone(phone);
        customer.setEmail(email);

        customer.setPasswordHash(
                passwordEncoder.encode(request.password()));

        customer.setRole("CUSTOMER");
        customer.setStatus("ACTIVE");

        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerResponse(
                savedCustomer.getId(),
                savedCustomer.getName(),
                savedCustomer.getEmail(),
                savedCustomer.getPhone(),
                savedCustomer.getRole(),
                savedCustomer.getStatus()
        );
    }
}

