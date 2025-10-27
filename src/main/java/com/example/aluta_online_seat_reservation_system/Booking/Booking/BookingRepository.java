package com.example.aluta_online_seat_reservation_system.Booking.Booking;

import com.example.aluta_online_seat_reservation_system.Booking.BookingPayment;
import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByStudents(Student student);

    List<Booking> findByStaff(Staff staff);

    List<Booking> findBookingsByBuses(Bus bus);

    Booking findBookingsByPayments(BookingPayment payment);

    @Query("SELECT b from Booking b WHERE b.bookingStatus='active'")
    List<Booking> findActiveBookings();

    @Query("SELECT b from Booking b WHERE b.bookingStatus='cancelled'")
    List<Booking> findCancelledBookings();
}
