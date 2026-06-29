package com.lcom.hotel.services;

import com.lcom.hotel.entities.Hotel;

import java.util.List;

public interface HotelService  {

    // create
    Hotel create(Hotel hotel);

    //get all hotel
     List<Hotel> getAll();

    //get single hotel
    Hotel getSingleHotelById(String id);

}
