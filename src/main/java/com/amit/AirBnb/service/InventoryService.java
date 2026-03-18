package com.amit.AirBnb.service;


import com.amit.AirBnb.dto.HotelDto;
import com.amit.AirBnb.dto.HotelPriceDto;
import com.amit.AirBnb.dto.HotelSearchRequest;
import com.amit.AirBnb.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
