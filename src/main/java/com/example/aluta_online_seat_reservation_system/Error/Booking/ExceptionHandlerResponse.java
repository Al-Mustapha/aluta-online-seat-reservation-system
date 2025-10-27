package com.example.aluta_online_seat_reservation_system.Error.Booking;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
@ResponseStatus
public class ExceptionHandlerResponse extends ResponseEntityExceptionHandler {
    @ExceptionHandler(BookingsNotFoundException.class)
    public ResponseEntity<ErrorMessage> bookingsNotFoundException(BookingsNotFoundException bookingsNotFoundException,
                                                                      WebRequest request){
        ErrorMessage errorMessage =
                new ErrorMessage(HttpStatus.NOT_FOUND, "No Available bookings Found");
        return ResponseEntity.status(errorMessage.getStatus()).body(errorMessage);
    }
}
