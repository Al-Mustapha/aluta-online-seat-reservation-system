package com.example.aluta_online_seat_reservation_system.Booking.Booking;

import com.example.aluta_online_seat_reservation_system.Authentication.BookingStatus;
import com.example.aluta_online_seat_reservation_system.Authentication.JwtUtils;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPayment;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPaymentRepository;
import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Bus.BusRepository;
import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurRepository;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Staff.StaffRepository;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.example.aluta_online_seat_reservation_system.Student.StudentRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BusRepository busRepository;
    private final BookingRepository bookingRepository;
    private final JwtUtils jwtUtils;
    private final StudentRepository studentRepository;
    private final StaffRepository staffRepository;

    private final BookingPaymentRepository bookingPaymentRepository;

    private final ChauffeurRepository chauffeurRepository;

    public Booking bookABus(Integer busNumber, HttpServletRequest httpServletRequest) {

        Bus bus =
                busRepository.findBusByBusNumber(busNumber);

        Booking booking =
                new Booking();

        String header = httpServletRequest.getHeader("Authorization");
        String token = header.substring(7);

        String username =
                jwtUtils.extractUsername(token);

        Student student =
                studentRepository.findByUsername(username);
        Staff staff =
                staffRepository.findByUsername(username);

        booking.addStudent(student);
        booking.addStaff(staff);
        booking.addBus(bus);

        if (bus.getVacancy().intValue() == 0) {
            bus.setAvailable(false);
        }
        bus.setVacancy(bus.getVacancy().intValue()-1);
        busRepository.save(bus);
        booking.setBookingStatus(BookingStatus.active);
        return bookingRepository.save(booking);
    }

    public List<Booking> viewStudentBookings(String student) {
        Student findStudent =
                studentRepository.findByRegistrationNumber(student);
        return bookingRepository.findByStudents(findStudent);
    }

    public List<Booking> viewAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking findBookingDetails(Integer bookingId) {
        return bookingRepository.findById(bookingId).get();
    }

    public void deleteBookingById(Integer bookingId, HttpServletRequest httpServletRequest) {
        Booking booking =
                bookingRepository.findById(bookingId).get();

        String header  = httpServletRequest.getHeader("authorization");
        String token = header.substring(7);
        String username = jwtUtils.extractUsername(token);

        Student student =
                studentRepository.findByUsername(username);
        Staff staff =
                staffRepository.findByUsername(username);

        List<BookingPayment> bookingPayment =
                booking.getPayments();
        List<Bus> buses =
                booking.getBuses();
        booking.removePayment(bookingPayment);
        booking.removeStudent(student);
        booking.removeStaff(staff);
        booking.removeBus(buses);
        bookingRepository.save(booking);
    }

    public List<Booking> viewStaffBookings(String staff) {
        Staff findStaff =
                staffRepository.findByStaffNumber(staff);
        return bookingRepository.findByStaff(findStaff);
    }

    public List<Booking> findActiveBookings() {
        return bookingRepository.findActiveBookings();
    }

    public List<Booking> findCancelledBookings() {
        return bookingRepository.findCancelledBookings();
    }

    public List<Booking> chauffeurFindActiveBookings(HttpServletRequest httpServletRequest) {

        String header  = httpServletRequest.getHeader("authorization");
        String token = header.substring(7);
        String username = jwtUtils.extractUsername(token);

        Chauffeur chauffeur =
                chauffeurRepository.findByUsername(username);

        Bus bus =
                busRepository.findBusByChauffeur(chauffeur);

        List<Booking> bookings =
                bookingRepository.findBookingsByBuses(bus);
        List<Booking> activeBookings =
                new ArrayList<>();

        for (Booking booking: bookings)
            if (booking.getBookingStatus().equals(BookingStatus.active))
                activeBookings.add(booking);

        return activeBookings;
    }
}
