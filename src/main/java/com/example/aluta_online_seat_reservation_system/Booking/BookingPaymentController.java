package com.example.aluta_online_seat_reservation_system.Booking;

import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookingPayment/")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class BookingPaymentController {

    private final BookingPaymentService bookingPaymentService;

    @PostMapping("pay/{bookingId}")
    public ResponseEntity<String> pay(@PathVariable("bookingId") Integer bookingId,
                                      HttpServletRequest request
                      ) throws JSONException, JsonProcessingException {
        return bookingPaymentService.pay(bookingId, request);
    }

    @GetMapping("verify/{reference}")
    public ResponseEntity<String> verifyPayment(@PathVariable("reference") String reference) throws JSONException {
        return bookingPaymentService.verifyPayment(reference);
    }

    @PostMapping("paystack-webhook")
    public ResponseEntity<String> handleWebhook(@RequestBody String payload) throws JSONException {
        return bookingPaymentService.handleWebhook(payload);
    }

    @GetMapping("viewPaymentDetails/{reference}")
    public BookingPayment viewPaymentDetails(@PathVariable("reference") String reference){
        return bookingPaymentService.viewPaymentDetails(reference);
    }

    @GetMapping("viewStudentPayments/{student}")
    public List<BookingPayment> findStudentPayments(@PathVariable("student")
                                                        Student student){
        return bookingPaymentService.findStudentPayments(student);
    }

    @GetMapping("viewStaffPayments/{staff}")
    public List<BookingPayment> findStaffPayments(@PathVariable("staff")
                                                  Staff staff){
        return bookingPaymentService.findStaffPayments(staff);
    }

    @DeleteMapping("deletePayment/{id}")
    public void deletePaymentById(@PathVariable("id") Long id,
                                  HttpServletRequest httpServletRequest){
        bookingPaymentService.deletePaymentById(id, httpServletRequest);
    }

    @GetMapping("findAllPayments")
    public List<BookingPayment> findAllPayments(){
        return bookingPaymentService.findAllPayments();
    }


}
