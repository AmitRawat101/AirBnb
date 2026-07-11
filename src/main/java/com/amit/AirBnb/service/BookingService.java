package com.amit.AirBnb.service;

import com.amit.AirBnb.dto.BookingDto;
import com.amit.AirBnb.dto.BookingRequest;
import com.amit.AirBnb.dto.GuestDto;
import com.amit.AirBnb.dto.HotelReportDto;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);


    List<BookingDto> getAllBookingsByHotelId(Long hotelId);

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDto> getMyBookings();
}
