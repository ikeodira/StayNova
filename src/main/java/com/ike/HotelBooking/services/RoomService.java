package com.ike.HotelBooking.services;

import com.ike.HotelBooking.dtos.Response;
import com.ike.HotelBooking.dtos.RoomDTO;
import com.ike.HotelBooking.enums.RoomType;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

public interface RoomService {

    Response addRoom(RoomDTO roomDTO, MultipartFile image);

    Response updateRoom(RoomDTO roomDTO, MultipartFile image);

    Response getAllRooms();

    Response getRoomById(Long id);

    Response deleteRoom(Long id);

    Response getAvailableRooms(LocalDate checkInDate, LocalDate checkOutDate, RoomType roomType);

    List<RoomType> getAllRoomTypes();

    Response searchRoom(String input);

}
