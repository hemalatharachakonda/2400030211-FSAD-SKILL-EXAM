package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Booking;

public interface BookingService 
{
    Booking addBooking(Booking booking);
    String deleteBooking(int id);
}