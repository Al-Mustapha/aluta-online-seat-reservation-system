package com.example.aluta_online_seat_reservation_system.Booking;

import com.example.aluta_online_seat_reservation_system.Authentication.BookingPaymentStatus;
import com.example.aluta_online_seat_reservation_system.Authentication.JwtUtils;
import com.example.aluta_online_seat_reservation_system.Booking.Booking.Booking;
import com.example.aluta_online_seat_reservation_system.Booking.Booking.BookingRepository;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Staff.StaffRepository;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.example.aluta_online_seat_reservation_system.Student.StudentRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class BookingPaymentService {

    private final BookingPaymentRepository bookingPaymentRepository;
    private RestTemplate restTemplate = new RestTemplate();

    private final BookingRepository bookingRepository;

    private final StudentRepository studentRepository;

    private final StaffRepository staffRepository;

    private final JwtUtils jwtUtils;

    @Value("${paystack.secretKey}")
    private String key;

    public ResponseEntity<String> pay(Integer bookingId, HttpServletRequest request) throws JSONException, JsonProcessingException {
        String url = "https://api.paystack.co/transaction/initialize";
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth(key);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        Booking booking =
                bookingRepository.findById(bookingId).get();

        String header  = request.getHeader("authorization");
        String token = header.substring(7);
        String username = jwtUtils.extractUsername(token);

        Student student =
                studentRepository.findByUsername(username);

        Staff staff =
                staffRepository.findByUsername(username);

        BookingPayment bookingPayment =
                new BookingPayment();
        bookingPayment.setAmount(200);
        if (!Objects.isNull(student)) {
            bookingPayment.setEmail(student.getEmail());
            bookingPayment.addStudent(student);
        }
        if (!Objects.isNull(staff)) {
            bookingPayment.setEmail(staff.getEmail());
            bookingPayment.addStaff(staff);
        }

        bookingPayment.setName("Bus Booking");

        HttpEntity<BookingPayment> entity = new HttpEntity<>(bookingPayment, httpHeaders);
         ResponseEntity<String> responseEntity = restTemplate.exchange(
           url,
           HttpMethod.POST,
           entity,
           String.class
         );
         JSONObject jsonObject = new JSONObject(responseEntity.getBody());
        bookingPayment.setReference(jsonObject.getJSONObject("data").getString("reference"));
        bookingPayment.setStatus(BookingPaymentStatus.Not_paid);
        bookingPayment.setPaymentDate(LocalDate.now());
        bookingPayment.setPaymentTime(LocalDateTime.now());
        bookingPaymentRepository.save(bookingPayment);

        booking.addPayment(bookingPayment);
        bookingRepository.save(booking);

         if (responseEntity.getStatusCode() == HttpStatus.OK){
             return ResponseEntity.ok(responseEntity.getBody());
         }
         else {
             return new ResponseEntity<String>("Payment initialization failed", HttpStatus.INTERNAL_SERVER_ERROR);
         }
    }

    public ResponseEntity<String> verifyPayment(String reference) throws JSONException {
        String url = "https://api.paystack.co/transaction/verify";
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth(key);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

        BookingPayment bookingPayment =
                bookingPaymentRepository.findByReference(reference);

        String verifyPayment = "https://api.paystack.co/transaction/verify/" + reference;
        ResponseEntity<String> verifyResponse =
                restTemplate.exchange(
                        verifyPayment,
                        HttpMethod.GET,
                        entity,
                        String.class
                );
        JSONObject jsonObject = new JSONObject(verifyResponse.getBody());
        String status = jsonObject.getJSONObject("data").getString("status");
        if (verifyResponse.getStatusCode() == HttpStatus.OK){

            return ResponseEntity.ok(verifyResponse.getBody());
        }
        else {
            return ResponseEntity.internalServerError().body("Payment verification failed");
        }

    }

    public ResponseEntity<String> handleWebhook(String payload) throws JSONException {
        JSONObject jsonObject = new JSONObject(payload);

        String status = jsonObject.getJSONObject("data").getString("status");
        if (status.equalsIgnoreCase("success")){
            BookingPayment bookingPayment =
                    bookingPaymentRepository.findByReference(
                            jsonObject.getJSONObject("data").getString("reference"));
            bookingPayment.setStatus(BookingPaymentStatus.Paid);
            bookingPaymentRepository.save(bookingPayment);
        }

        System.out.println(payload);
        return ResponseEntity.ok(payload);
    }

    public BookingPayment viewPaymentDetails(String reference) {
        return bookingPaymentRepository.findByReference(reference);
    }

    public List<BookingPayment> findStudentPayments(Student student) {
        return bookingPaymentRepository.findBookingPaymentsByStudents(student);
    }

    public List<BookingPayment> findStaffPayments(Staff staff) {
        return bookingPaymentRepository.findBookingPaymentsByStaff(staff);
    }

    public void deletePaymentById(Long id, HttpServletRequest httpServletRequest) {

        BookingPayment bookingPayment =
                bookingPaymentRepository.findById(id).get();

        String header  = httpServletRequest.getHeader("authorization");
        String token = header.substring(7);
        String username = jwtUtils.extractUsername(token);

        Student student =
                studentRepository.findByUsername(username);
        Staff staff =
                staffRepository.findByUsername(username);

        Booking booking =
                bookingRepository.findBookingsByPayments(bookingPayment);

        bookingPayment.removeStudent(student);
        bookingPayment.removeStaff(staff);
        booking.removePayment(bookingPayment);
        bookingRepository.save(booking);
        bookingPaymentRepository.save(bookingPayment);
        bookingPaymentRepository.delete(bookingPayment);
    }

    public List<BookingPayment> findAllPayments() {
        return bookingPaymentRepository.findAll();
    }
}
