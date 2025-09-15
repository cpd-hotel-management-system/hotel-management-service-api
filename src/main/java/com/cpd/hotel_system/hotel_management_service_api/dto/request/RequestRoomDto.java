package com.cpd.hotel_system.hotel_management_service_api.dto.request;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestRoomDto {
    private String roomNumber;
    private int bedCount;
    private BigDecimal price;
    private String roomType;
    private boolean isAvailable;
    private String branchId;
}
