
package com.tiffin.tiffin_service.customer.address.dto;

import java.math.BigDecimal;

public record AddressResponse(

        Long id,
        Long userId,
        String addressLine,
        String landmark,
        String city,
        String state,
        String pincode,
        BigDecimal latitude,
        BigDecimal longitude,
        Boolean isDefault

) {}
