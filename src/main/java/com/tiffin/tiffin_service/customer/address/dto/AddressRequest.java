
package com.tiffin.tiffin_service.customer.address.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record AddressRequest(

        @NotBlank(message = "Address is required")
        @Size(max = 255)
        String addressLine,

        @Size(max = 150)
        String landmark,

        @NotBlank(message = "City is required")
        @Size(max = 100)
        String city,

        @NotBlank(message = "State is required")
        @Size(max = 100)
        String state,

        @NotBlank(message = "PIN code is required")
        @Pattern(
                regexp = "^[0-9]{6}$",
                message = "PIN code must contain exactly 6 digits"
        )
        String pincode,

        @DecimalMin("-90.0")
        @DecimalMax("90.0")
        @Digits(integer = 2, fraction = 8)
        BigDecimal latitude,

        @DecimalMin("-180.0")
        @DecimalMax("180.0")
        @Digits(integer = 3, fraction = 8)
        BigDecimal longitude,

        Boolean isDefault

) {}
