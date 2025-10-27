package com.example.aluta_online_seat_reservation_system.Booking.Booking;

import com.example.aluta_online_seat_reservation_system.Authentication.BookingStatus;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPayment;
import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.cglib.core.Local;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Data
public class Booking {

    @Id
    @SequenceGenerator(
            name = "generator",
            sequenceName = "generator",
            allocationSize = 1

    )
    @GeneratedValue(generator = "generator")
    private Integer bookingId;
    private LocalDateTime bookingTime = LocalDateTime.now();
    private LocalDate bookingDate = LocalDate.now();

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;
//    @JsonIgnore
    @ManyToMany(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER

    )
    @JoinTable(
            name = "booking_student",
            joinColumns = @JoinColumn(name = "bookingId"),
            inverseJoinColumns = @JoinColumn(name = "registrationNumber")
    )
    private List<Student> students = new ArrayList<>();

    @ManyToMany(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinTable(
            name = "booking_staff",
            joinColumns = @JoinColumn(name = "bookingId"),
            inverseJoinColumns = @JoinColumn(name = "staffNumber")
    )
    private List<Staff> staff = new ArrayList<>();

//    @JsonIgnore
    @ManyToMany(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinTable(
            name = "busBooking_payment",
            joinColumns = @JoinColumn(name = "bookingId"),
            inverseJoinColumns = @JoinColumn(name = "paymentId")
    )
    private List<BookingPayment> payments = new ArrayList<>();

    @ManyToMany(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinTable(
            name = "booking_bus",
            joinColumns = @JoinColumn(name = "bookingId"),
            inverseJoinColumns = @JoinColumn(name = "busNumber")
    )
    private List<Bus> buses = new ArrayList<>();

    public void addPayment(BookingPayment payment){
        this.payments.add(payment);
    }


    public void addStudent(Student student){
        this.students.add(student);
    }

    public void addStaff(Staff staff){
        this.staff.add(staff);
    }

    public void addBus(Bus bus){
        this.buses.add(bus);
    }

    public void removePayment(List<BookingPayment> bookingPayment){
        this.payments.remove(bookingPayment);
    }

    public void removePayment(BookingPayment bookingPayment){
        this.payments.remove(bookingPayment);
    }
    public void removeStudent(Student student) {
        this.students.remove(student);
    }

    public void removeStaff(Staff staff){
        this.staff.remove(staff);
    }

    public void removeBus(List<Bus> bus){
        this.buses.remove(bus);
    }

}
