package com.example.aluta_online_seat_reservation_system.Staff;

import com.example.aluta_online_seat_reservation_system.Booking.Booking.Booking;
import com.example.aluta_online_seat_reservation_system.Booking.Booking.BookingRepository;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPayment;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPaymentRepository;
import com.example.aluta_online_seat_reservation_system.Security.UserRole;
import com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification.StaffAccountVerification;
import com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification.StaffAccountVerificationRepository;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.example.aluta_online_seat_reservation_system.Student.StudentAccountVerification.StudentAccountVerification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import static com.example.aluta_online_seat_reservation_system.Security.UserRole.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class StaffService {

    private final StaffRepository staffRepository;

    private final StaffAccountVerificationRepository staffAccountVerificationRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final BookingRepository bookingRepository;

    private final BookingPaymentRepository bookingPaymentRepository;

    public String createAccount(Staff staff) {

        if (staff.getPassword().equals(staff.getConfirmPassword())) {
            staff.setPassword(bCryptPasswordEncoder.encode(staff.getPassword()));
            staff.setConfirmPassword(bCryptPasswordEncoder.encode(staff.getConfirmPassword()));
            staff.setRole(STAFF);
            String token = UUID.randomUUID().toString();
            String link =
                    "http://localhost:8080/staff/v1/verifyAccount?token=" + token;
            log.info("Click the link {} to verify your account", link);

            StaffAccountVerification staffAccountVerification =
                    new StaffAccountVerification(token, staff);
            staffAccountVerificationRepository.save(staffAccountVerification);
            return "Account created successfully.";
        }
        else {
            return "The passwords must be consistent.";
        }
    }

    public Staff viewProfile(String staffNumber) {
        return staffRepository.findByStaffNumber(staffNumber);
    }

    public String editProfile(String staffNumber, StaffUpdateModel staffUpdateModel) {
        Staff staff = staffRepository.findByStaffNumber(staffNumber);
        staff.setFirstname(staffUpdateModel.getFirstname());
        staff.setMiddlename(staffUpdateModel.getMiddlename());
        staff.setLastname(staffUpdateModel.getLastname());
        staff.setDateOfBirth(staffUpdateModel.getDateOfBirth());
        staffRepository.save(staff);
        return "Profile Updated.";
    }

    public String deleteProfile(String staffNumber) {
        Staff staff =
                staffRepository.findByStaffNumber(staffNumber);

        List<Booking> bookings =
                bookingRepository.findByStaff(staff);
        List<BookingPayment> payments =
                bookingPaymentRepository.findBookingPaymentsByStaff(staff);


        StaffAccountVerification staffAccountVerification =
                staffAccountVerificationRepository.findStaffAccountVerificationByStaff(staff);

        if (!Objects.isNull(staffAccountVerification))
            staffAccountVerificationRepository.delete(staffAccountVerification);

        for (Booking booking: bookings) {
            booking.setStaff(null);
            booking.setBuses(null);
        }
        bookingRepository.saveAll(bookings);

        for (BookingPayment bookingPayment: payments)
            bookingPayment.setStaff(null);
        bookingPaymentRepository.saveAll(payments);

        bookingRepository.deleteAll(bookings);
        bookingPaymentRepository.deleteAll(payments);
        staffRepository.delete(staff);
        return "Staff deleted successfully.";
    }

    public String verifyAccount(String token) {
        StaffAccountVerification staffAccountVerification =
                staffAccountVerificationRepository.findByToken(token);

        Calendar calendar = Calendar.getInstance();

        if (token.equals("")){
            return "No token provided for verification";
        }

        if (staffAccountVerification.getExpirationTime().getTime() - calendar.getTime().getTime() <= 0) {
            staffAccountVerificationRepository.delete(staffAccountVerification);
            return "Verification token expired. Verification failed";
        }

            Staff staff =
                    staffAccountVerification.getStaff();
            staff.setEnabled(true);
            staffRepository.save(staff);
            return "Account Verified.";
    }

    public List<Staff> findAllStaff() {
        return staffRepository.findAll();
    }
}
