package com.cpd.hotel_system.hotel_management_service_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name="room")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Room {

    @Id
    @Column(name = "room_id", length = 80)
    private String roomId;

    @Column(name = "room_number",nullable = false, length = 80)
    private String roomNumber;

    @Column(name = "room_type",nullable = false, length = 80)
    private String roomType;

    @Column(name = "bed_count")
    private int bedCount;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "is_available",nullable = false)
    private boolean isAvailable;

    @ManyToOne
    @JoinColumn(name="branch_id")
    private Branch branch;

    @OneToMany(mappedBy = "room")
    private List<Facility> facilities;

    @OneToMany(mappedBy = "room")
    private List<RoomImage> roomImages;
}
