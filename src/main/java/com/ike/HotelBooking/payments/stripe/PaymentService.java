package com.ike.HotelBooking.payments.stripe;

import com.ike.HotelBooking.dtos.NotificationDTO;
import com.ike.HotelBooking.entities.Booking;
import com.ike.HotelBooking.entities.PaymentEntity;
import com.ike.HotelBooking.enums.NotificationType;
import com.ike.HotelBooking.enums.PaymentGateway;
import com.ike.HotelBooking.enums.PaymentStatus;
import com.ike.HotelBooking.exceptions.NotFoundException;
import com.ike.HotelBooking.payments.stripe.dto.PaymentRequest;
import com.ike.HotelBooking.repositories.BookingRepository;
import com.ike.HotelBooking.repositories.PaymentRepository;
import com.ike.HotelBooking.services.NotificationService;
import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentService {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final NotificationService notificationService;

    @Value("${stripe.api.public.key}")
    private String secretekey;


    public String createPaymentIntent(PaymentRequest paymentRequest){
        Stripe.apiKey = secretekey;

        String bookingReference = paymentRequest.getBookingReference();

        Booking booking = bookingRepository.findByBookingReference(bookingReference).orElseThrow(()-> new NotFoundException("Booking Reference not found"));

        if(booking.getPaymentStatus() == PaymentStatus.COMPLETED){
            throw new NotFoundException("Payment already made for this booking");
        }

        try{
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(paymentRequest.getAmount().multiply(BigDecimal.valueOf(100)).longValue())
                    .setCurrency("usd")
                    .putMetadata("bookingReference", bookingReference)
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);
            return intent.getClientSecret();

        }catch (Exception e){
            throw new RuntimeException("Error Creating Payment Intent");
        }

    }

    public void updatePaymentBooking(PaymentRequest paymentRequest){
        String bookingReference = paymentRequest.getBookingReference();

        Booking booking = bookingRepository.findByBookingReference(bookingReference).orElseThrow(()-> new NotFoundException("Booking Reference not found"));

        PaymentEntity payment = new PaymentEntity();
        payment.setPaymentGateway(PaymentGateway.STRIPE);
        payment.setAmount(paymentRequest.getAmount());
        payment.setTransactionId(paymentRequest.getTransactionId());
        payment.setPaymentStatus(paymentRequest.isSuccess() ? PaymentStatus.COMPLETED : PaymentStatus.FAILED);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setBookingReference(bookingReference);
        payment.setUser(booking.getUser());

        if(!paymentRequest.isSuccess()){
            payment.setFailureReason(paymentRequest.getFailureReason());
        }

        paymentRepository.save(payment); //Save payment to database

        //create and send notification
        NotificationDTO notificationDTO = NotificationDTO.builder()
                .recipient(booking.getUser().getEmail())
                .type(NotificationType.EMAIL)
                .bookingReference(bookingReference)
                .build();

        if(paymentRequest.isSuccess()){
            booking.setPaymentStatus(PaymentStatus.COMPLETED);
            bookingRepository.save(booking);
            notificationDTO.setSubject("Booking Payment Successful");
            notificationDTO.setBody("Congratulation!! Your payment for booking with reference: "+ bookingReference + " is successful");
            notificationService.sendEmail(notificationDTO);
        }else{
            booking.setPaymentStatus(PaymentStatus.FAILED);
            bookingRepository.save(booking);
            notificationDTO.setSubject("Booking Payment Failed");
            notificationDTO.setBody("Your payment for booking with reference: "+ bookingReference + " failed with reason: "+paymentRequest.getBookingReference());
            notificationService.sendEmail(notificationDTO);
        }

    }


}
