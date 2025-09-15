package com.cpd.hotel_system.hotel_management_service_api.service;

import com.cpd.hotel_system.hotel_management_service_api.dto.request.RequestBranchDto;
import com.cpd.hotel_system.hotel_management_service_api.dto.response.ResponseBranchDto;
import com.cpd.hotel_system.hotel_management_service_api.dto.response.paginate.ResponseBranchPaginateDto;

public interface BranchService {
    public void create(RequestBranchDto dto);
    public void update(RequestBranchDto dto,String branchId);
    public void delete(String branchId);
    public ResponseBranchDto findById(String branchId);
    public ResponseBranchPaginateDto findAll(int page, int size, String searchText);
    public ResponseBranchPaginateDto findAllByHotelId(int page, int size, String hotelId, String searchText);
}
