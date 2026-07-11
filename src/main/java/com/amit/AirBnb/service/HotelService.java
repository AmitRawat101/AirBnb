package com.amit.AirBnb.service;


import com.amit.AirBnb.dto.HotelDto;
import com.amit.AirBnb.dto.HotelInfoDto;

import java.util.List;

public interface HotelService {
    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void deleteHotelById(Long id);

    void activateHotel(Long hotelId);

    HotelInfoDto getHotelInfoById(Long hotelID);

    List<HotelDto> getAllHotels();
}
