package com.example.aluta_online_seat_reservation_system.Booking.Booking;

import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/booking/")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("bookABus/{busNumber}")
    public Booking bookABus(@PathVariable("busNumber") Integer busNumber,
                        HttpServletRequest httpServletRequest
    ){
        return bookingService.bookABus(busNumber, httpServletRequest);
    }

    @GetMapping("viewBookingDetails/{bookingId}")
    public Booking findBookingDetails(@PathVariable("bookingId") Integer bookingId){
        return bookingService.findBookingDetails(bookingId);
    }

    @GetMapping("viewAllBookings")
    public List<Booking> viewAllBookings(){
        return bookingService.viewAllBookings();
    }

    @GetMapping("viewStudentBookings/{student}")
    public List<Booking> viewStudentBookings(@PathVariable("student") String student){
        return bookingService.viewStudentBookings(student);
    }
    @GetMapping("viewStaffBookings/{staff}")
    public List<Booking> viewStaffBookings(@PathVariable("staff") String staff){
        return bookingService.viewStaffBookings(staff);
    }

    @DeleteMapping("deleteBookingById/{bookingId}")
    public void deleteBookingById(@PathVariable("bookingId") Integer bookingId,
                                  HttpServletRequest httpServletRequest){
        bookingService.deleteBookingById(bookingId, httpServletRequest);
    }

    @GetMapping("findActiveBookings")
    public List<Booking> findActiveBookings(){
        return bookingService.findActiveBookings();
    }

    @GetMapping("findCancelledBookings")
    public List<Booking> findCancelledBookings(){
        return bookingService.findCancelledBookings();
    }

    @GetMapping("chauffeurFindActiveBookings")
    public List<Booking> chauffeurFindActiveBookings(HttpServletRequest httpServletRequest){
        return bookingService.chauffeurFindActiveBookings(httpServletRequest);
    }
}
