package com.example.aluta_online_seat_reservation_system.Error.Booking;


public class BookingsNotFoundException extends Exception {
    public BookingsNotFoundException() {
        super();
    }

    public BookingsNotFoundException(String message) {
        super(message);
    }

    public BookingsNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public BookingsNotFoundException(Throwable cause) {
        super(cause);
    }

    protected BookingsNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
