package com.example.aluta_online_seat_reservation_system.Student.StudentAccountVerification;

import com.example.aluta_online_seat_reservation_system.Student.Student;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Calendar;
import java.util.Date;

@Entity
@Data
public class StudentAccountVerification {

    @SequenceGenerator(
            name = "idGenerator",
            sequenceName = "idGenerator",
            initialValue = 1,
            allocationSize = 1
    )

    @Id
    @GeneratedValue(
            generator = "idGenerator"
    )
    private Long id;
    @Column(nullable = false)
    private String token;
    @Column(nullable = false)
    private Date expirationTime;

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "studentRegistrationNumber",
            nullable = false
    )
    private Student student;

    public StudentAccountVerification(
                                      String token, Date expirationTime, Student student) {
        this.token = token;
        this.expirationTime = calculateExpirationTime();
        this.student = student;
    }

    private Date calculateExpirationTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime());
        calendar.add(calendar.MINUTE, 10);
        return new Date(calendar.getTime().getTime());
    }

    public StudentAccountVerification(String token, Student student) {
        this.token = token;
        this.student = student;
        this.expirationTime = calculateExpirationTime();
    }

    public StudentAccountVerification() {
    }
}
