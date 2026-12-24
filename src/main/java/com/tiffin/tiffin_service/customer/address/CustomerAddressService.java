
package com.tiffin.tiffin_service.customer.address;

import com.tiffin.tiffin_service.customer.address.dto.AddressRequest;
import com.tiffin.tiffin_service.customer.address.dto.AddressResponse;
import com.tiffin.tiffin_service.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerAddressService {

    private final CustomerAddressRepository addressRepository;

    public CustomerAddressService(
            CustomerAddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    // Save a new customer address
    @Transactional
    public AddressResponse saveAddress(
            Long userId,
            AddressRequest request) {

        boolean firstAddress = !addressRepository.existsByUserId(userId);

        CustomerAddress address = new CustomerAddress();

        mapRequestToEntity(request, address);

        address.setUserId(userId);

        // First address automatically becomes default
        boolean makeDefault = firstAddress ||
                Boolean.TRUE.equals(request.isDefault());

        if (makeDefault) {
            resetDefaultAddress(userId);
        }

        address.setIsDefault(makeDefault);

        CustomerAddress savedAddress =
                addressRepository.save(address);

        return mapToResponse(savedAddress);
    }

    // Get all addresses of a customer
    @Transactional(readOnly = true)
    public List<AddressResponse> getAddresses(Long userId) {

        return addressRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update an existing address
    @Transactional
    public AddressResponse updateAddress(
            Long userId,
            Long addressId,
            AddressRequest request) {

        CustomerAddress address = addressRepository
                .findByIdAndUserId(addressId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"));

        mapRequestToEntity(request, address);

        if (Boolean.TRUE.equals(request.isDefault())) {
            resetDefaultAddress(userId);
            address.setIsDefault(true);
        }

        return mapToResponse(addressRepository.save(address));
    }

    // Delete an address
    @Transactional
    public void deleteAddress(Long userId, Long addressId) {

        CustomerAddress address = addressRepository
                .findByIdAndUserId(addressId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"));

        boolean wasDefault = Boolean.TRUE.equals(address.getIsDefault());

        addressRepository.delete(address);

        // Promote another address if the default was deleted
        if (wasDefault) {
            addressRepository.findByUserId(userId)
                    .stream()
                    .findFirst()
                    .ifPresent(nextAddress -> {
                        nextAddress.setIsDefault(true);
                        addressRepository.save(nextAddress);
                    });
        }
    }

    // Set an address as default
    @Transactional
    public AddressResponse setDefaultAddress(
            Long userId,
            Long addressId) {

        CustomerAddress address = addressRepository
                .findByIdAndUserId(addressId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"));

        resetDefaultAddress(userId);

        address.setIsDefault(true);

        return mapToResponse(addressRepository.save(address));
    }

    // Reset all existing default addresses
    private void resetDefaultAddress(Long userId) {

        List<CustomerAddress> addresses =
                addressRepository.findByUserId(userId);

        addresses.forEach(address -> {
            address.setIsDefault(false);
        });

        addressRepository.saveAll(addresses);
    }

    // Copy request fields into entity
    private void mapRequestToEntity(
            AddressRequest request,
            CustomerAddress address) {

        address.setAddressLine(request.addressLine());
        address.setLandmark(request.landmark());
        address.setCity(request.city());
        address.setState(request.state());
        address.setPincode(request.pincode());
        address.setLatitude(request.latitude());
        address.setLongitude(request.longitude());
    }

    // Convert entity into response DTO
    private AddressResponse mapToResponse(
            CustomerAddress address) {

        return new AddressResponse(
                address.getId(),
                address.getUserId(),
                address.getAddressLine(),
                address.getLandmark(),
                address.getCity(),
                address.getState(),
                address.getPincode(),
                address.getLatitude(),
                address.getLongitude(),
                address.getIsDefault()
        );
    }
}
