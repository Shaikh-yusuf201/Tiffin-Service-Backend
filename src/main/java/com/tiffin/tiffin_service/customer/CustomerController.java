package com.tiffin.tiffin_service.customer;


import com.tiffin.tiffin_service.customer.dto.CustomerRegistrationRequest;
import com.tiffin.tiffin_service.customer.dto.CustomerResponse;
import com.tiffin.tiffin_service.customer.dto.CustomerProfileResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerProfileService customerProfileService;

    public CustomerController(CustomerService customerService , CustomerProfileService customerProfileService) {
        this.customerService = customerService;
        this.customerProfileService = customerProfileService;
    }

    @GetMapping("/profile")
    public ResponseEntity<CustomerProfileResponse> getProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(
                customerProfileService.getProfile(userDetails)
        );
    }

    @PostMapping("/register")
    public ResponseEntity<CustomerResponse> registerCustomer(
            @Valid @RequestBody CustomerRegistrationRequest request) {

        CustomerResponse response =
                customerService.registerCustomer(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
