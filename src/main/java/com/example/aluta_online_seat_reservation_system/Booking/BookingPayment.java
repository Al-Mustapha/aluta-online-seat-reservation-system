package com.example.aluta_online_seat_reservation_system.Booking;

import com.example.aluta_online_seat_reservation_system.Authentication.BookingPaymentStatus;
import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
public class BookingPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private double amount;
    private String reference;
    private String email;
    private LocalDate paymentDate = LocalDate.now();
    private LocalDateTime  paymentTime = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    private BookingPaymentStatus status;

    @ManyToMany(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinTable(
            name = "payment_student",
            joinColumns = @JoinColumn(name = "paymentId"),
            inverseJoinColumns = @JoinColumn(name = "registrationNumber")
    )
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        this.students.add(student);
    }

    @ManyToMany(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER

    )
    @JoinTable(
            name = "payment_staff",
            joinColumns = @JoinColumn(name = "paymentId"),
            inverseJoinColumns = @JoinColumn(name = "staffNumber")
    )
    private List<Staff> staff = new ArrayList<>();

    public void addStaff(Staff staff){
        this.staff.add(staff);
    }

    public void removeStudent(Student student){
        this.students.remove(student);
    };
    public void removeStaff(Staff staff){
        this.staff.remove(staff);
    };

}
