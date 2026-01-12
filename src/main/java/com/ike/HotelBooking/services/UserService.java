package com.ike.HotelBooking.services;

import com.ike.HotelBooking.dtos.LoginRequest;
import com.ike.HotelBooking.dtos.RegistrationRequest;
import com.ike.HotelBooking.dtos.Response;
import com.ike.HotelBooking.dtos.UserDTO;
import com.ike.HotelBooking.entities.User;

public interface  UserService {

    Response registerUser(RegistrationRequest registrationRequest);

    Response loginUser(LoginRequest loginRequest);

    Response getAllUsers();

    Response getOwnAccountDetails();

    User getCurrentLoggedInUser();

    Response deleteOwnAccount();

    Response getMyBookingHistory();

    Response updateOwnAccount(UserDTO userDTO);
}
