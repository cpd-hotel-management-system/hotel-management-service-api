package com.cpd.hotel_system.hotel_management_service_api.service;

import com.cpd.hotel_system.hotel_management_service_api.dto.request.RequestHotelDto;
import com.cpd.hotel_system.hotel_management_service_api.dto.request.RequestRoomDto;
import com.cpd.hotel_system.hotel_management_service_api.dto.response.ResponseRoomDto;
import com.cpd.hotel_system.hotel_management_service_api.dto.response.paginate.ResponseRoomPaginateDto;

public interface RoomService {
    public void create(RequestRoomDto dto);
    public void update(RequestHotelDto dto,String roomId);
    public void delete(String roomId);
    public ResponseRoomDto findById(String roomId);
    public ResponseRoomPaginateDto findAll(int page, int size);
}
