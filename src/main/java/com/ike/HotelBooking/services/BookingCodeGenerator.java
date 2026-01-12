package com.ike.HotelBooking.services;

import com.ike.HotelBooking.entities.BookingReference;
import com.ike.HotelBooking.repositories.BookingReferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;


@Service
@RequiredArgsConstructor
public class BookingCodeGenerator {

    private final BookingReferenceRepository bookingReferenceRepository;

    public String generateBookingReference(){
        String bookingReference;
        do {
            bookingReference = generateRandomAlphaNumericCode(10);

        }while (isBookingReferenceExists(bookingReference));

        saveBookingReferenceToDb(bookingReference);
        return  bookingReference;
    }

    private String generateRandomAlphaNumericCode(int length){

        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder(length);

        for(int i =0; i<length; i++){
            int index = random.nextInt(characters.length());
            stringBuilder.append(characters.charAt(index));
        }

        return stringBuilder.toString();
    }

    private boolean isBookingReferenceExists(String bookingReference){
        return bookingReferenceRepository.findByReferenceNo(bookingReference).isPresent();
    }

    private void saveBookingReferenceToDb(String reference){
        BookingReference newbookingReference = BookingReference.builder()
                .referenceNo(reference)
                .build();

        bookingReferenceRepository.save(newbookingReference);
    }
}
