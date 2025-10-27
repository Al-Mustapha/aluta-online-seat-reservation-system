package com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification;

import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Calendar;
import java.util.Date;

@Entity
@Data
public class StaffAccountVerification {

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
            name = "staffNumber",
            nullable = false
    )
    private Staff staff;

    public StaffAccountVerification(
                                      String token, Date expirationTime, Staff staff) {
        this.token = token;
        this.expirationTime = calculateExpirationTime();
        this.staff = staff;
    }

    private Date calculateExpirationTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime());
        calendar.add(calendar.MINUTE, 10);
        return new Date(calendar.getTime().getTime());
    }

    public StaffAccountVerification(String token, Staff staff) {
        this.token = token;
        this.staff = staff;
        this.expirationTime = calculateExpirationTime();
    }

    public StaffAccountVerification() {
    }
}
