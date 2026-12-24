
package com.tiffin.tiffin_service.customer.address;

import com.tiffin.tiffin_service.customer.address.dto.AddressRequest;
import com.tiffin.tiffin_service.customer.address.dto.AddressResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.tiffin.tiffin_service.customer.Customer;
import com.tiffin.tiffin_service.customer.CustomerRepository;

import java.util.List;

@RestController
@RequestMapping("/api/customer/addresses")
public class CustomerAddressController {

    private final CustomerAddressService addressService;
    private final CustomerRepository customerRepository;

    public CustomerAddressController(
            CustomerAddressService addressService,
            CustomerRepository customerRepository) {

        this.addressService = addressService;
        this.customerRepository = customerRepository;
    }

    // Save new address
    @PostMapping
    public ResponseEntity<AddressResponse> saveAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody AddressRequest request) {

        Long userId = getUserId(userDetails);

        AddressResponse response =
                addressService.saveAddress(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all customer addresses
    @GetMapping
    public ResponseEntity<List<AddressResponse>> getAddresses(
            @AuthenticationPrincipal UserDetails userDetails) {

        Long userId = getUserId(userDetails);

        return ResponseEntity.ok(
                addressService.getAddresses(userId)
        );
    }

    // Update address
    @PutMapping("/{id}")
    public ResponseEntity<AddressResponse> updateAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @Valid @RequestBody AddressRequest request) {

        Long userId = getUserId(userDetails);

        return ResponseEntity.ok(
                addressService.updateAddress(userId, id, request)
        );
    }

    // Delete address
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {

        Long userId = getUserId(userDetails);

        addressService.deleteAddress(userId, id);

        return ResponseEntity.noContent().build();
    }

    // Set default address
    @PatchMapping("/{id}/default")
    public ResponseEntity<AddressResponse> setDefaultAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {

        Long userId = getUserId(userDetails);

        return ResponseEntity.ok(
                addressService.setDefaultAddress(userId, id)
        );
    }

    // Get logged-in customer's database ID
    private Long getUserId(UserDetails userDetails) {

        Customer customer = customerRepository
                .findByEmail(userDetails.getUsername())
                .orElseThrow(() ->
                        new com.tiffin.tiffin_service.exception.ResourceNotFoundException("Customer not found"));

        return customer.getId();
    }
}
