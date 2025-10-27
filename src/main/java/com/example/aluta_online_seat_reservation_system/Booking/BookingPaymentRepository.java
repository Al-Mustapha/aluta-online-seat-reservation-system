package com.example.aluta_online_seat_reservation_system.Booking;

import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingPaymentRepository extends JpaRepository<BookingPayment, Long> {
    BookingPayment findByReference(String reference);
    List<BookingPayment> findBookingPaymentsByStudents(Student student);
    List<BookingPayment> findBookingPaymentsByStaff(Staff staff);

}
