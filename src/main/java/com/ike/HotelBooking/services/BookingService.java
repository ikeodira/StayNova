package com.ike.HotelBooking.services;

import com.ike.HotelBooking.dtos.BookingDTO;
import com.ike.HotelBooking.dtos.Response;

public interface BookingService {

    Response getAllBookings();

    Response createBooking(BookingDTO bookingDTO);
    Response findBookingByReferenceNo(String bookingReference);

    Response updateBooking(BookingDTO bookingDTO);
}
