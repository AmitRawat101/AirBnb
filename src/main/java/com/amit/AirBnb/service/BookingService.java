package com.amit.AirBnb.service;

import com.amit.AirBnb.dto.BookingDto;
import com.amit.AirBnb.dto.BookingRequest;
import com.amit.AirBnb.dto.GuestDto;

import java.util.List;

public interface BookingService {
    BookingDto initialiseBooking(BookingRequest bookingRequest);
    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);
}
