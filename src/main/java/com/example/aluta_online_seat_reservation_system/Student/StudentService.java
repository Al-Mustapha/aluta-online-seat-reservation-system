package com.example.aluta_online_seat_reservation_system.Student;

import com.example.aluta_online_seat_reservation_system.Booking.Booking.Booking;
import com.example.aluta_online_seat_reservation_system.Booking.Booking.BookingRepository;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPayment;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPaymentRepository;
import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Bus.BusRepository;
import com.example.aluta_online_seat_reservation_system.Security.UserRole;
import com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification.StaffAccountVerification;
import com.example.aluta_online_seat_reservation_system.Student.StudentAccountVerification.StudentAccountVerification;
import com.example.aluta_online_seat_reservation_system.Student.StudentAccountVerification.StudentAccountVerificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

import static com.example.aluta_online_seat_reservation_system.Security.UserRole.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final StudentAccountVerificationRepository studentAccountVerificationRepository;

    private final BookingRepository bookingRepository;

    private final BusRepository busRepository;

    private final BookingPaymentRepository bookingPaymentRepository;

    public String createAccount(Student student) {

        if (student.getPassword().equals(student.getConfirmPassword())) {
            student.setPassword(bCryptPasswordEncoder.encode(student.getPassword()));
            student.setConfirmPassword(bCryptPasswordEncoder.encode(student.getConfirmPassword()));
            student.setRole(STUDENT);
            String token = UUID.randomUUID().toString();
            String link =
                    "http://localhost:8080/student/v1/verifyAccount?token=" + token;
            log.info("Click the link {} to verify your account", link);

            StudentAccountVerification studentAccountVerification =
                    new StudentAccountVerification(token, student);
            studentAccountVerificationRepository.save(studentAccountVerification);
            return "Account created successfully.";
        }
        else {
            return "the two passwords must be consistent.";
        }
    }

    public Student viewProfile(String registrationNumber) {
        return studentRepository.findByRegistrationNumber(registrationNumber);
    }

    public String editProfile(String registrationNumber, StudentUpdateModel studentUpdateModel) {
        Student student = studentRepository.findByRegistrationNumber(registrationNumber);
        student.setFirstname(student.getFirstname());
        student.setMiddlename(student.getMiddlename());
        student.setLastname(student.getLastname());
        student.setDateOfBirth(studentUpdateModel.getDateOfBirth());
        student.setFaculty(studentUpdateModel.getFaculty());
        student.setDepartment(studentUpdateModel.getDepartment());
        student.setLevel(studentUpdateModel.getLevel());
        studentRepository.save(student);
        return "Profile Updated.";
    }

    public String deleteProfile(String registrationNumber) {
        Student student =
                studentRepository.findByRegistrationNumber(registrationNumber);

        List<Booking> bookings =
                bookingRepository.findByStudents(student);
        List<BookingPayment> payments =
                bookingPaymentRepository.findBookingPaymentsByStudents(student);


        StudentAccountVerification studentAccountVerification =
                studentAccountVerificationRepository.findStudentAccountVerificationByStudent(student);

        if (!Objects.isNull(studentAccountVerification))
            studentAccountVerificationRepository.delete(studentAccountVerification);

        for (Booking booking: bookings) {
            booking.setStudents(null);
            booking.setBuses(null);
        }
        bookingRepository.saveAll(bookings);

        for (BookingPayment bookingPayment: payments)
            bookingPayment.setStudents(null);
        bookingPaymentRepository.saveAll(payments);

        bookingRepository.deleteAll(bookings);
        bookingPaymentRepository.deleteAll(payments);
        studentRepository.delete(student);
        return "Student deleted successfully.";
    }

    public String verifyAccount(String token) {
        StudentAccountVerification studentAccountVerification =
                studentAccountVerificationRepository.findByToken(token);

        Calendar calendar = Calendar.getInstance();

        if (token.equals("")){
            return "No token provided for verification";
        }

        if (studentAccountVerification.getExpirationTime().getTime() - calendar.getTime().getTime() <= 0) {
            studentAccountVerificationRepository.delete(studentAccountVerification);
            return "Verification token expired. Verification failed";
        }

            Student student =
                    studentAccountVerification.getStudent();
            student.setEnabled(true);
            studentRepository.save(student);
            return "Account Verified.";
    }

    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
}
