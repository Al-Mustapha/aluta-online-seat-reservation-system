package com.example.aluta_online_seat_reservation_system.Bus;

import com.example.aluta_online_seat_reservation_system.Authentication.BusStatus;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPayment;
import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@RequiredArgsConstructor
@Data
public class Bus {

    @Id
    @SequenceGenerator(
            name = "generator",
            sequenceName = "generator",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "generator"
    )
    private Integer busNumber;
    private Integer busCapacity;
    private Integer vacancy;
    private boolean available;
    private String campusAvailable;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    @Enumerated(EnumType.STRING)
    private BusStatus busStatus;

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "chaufferId"
    )
    private Chauffeur chauffeur;

    public void setChauffeur(Chauffeur chauffeur){
        this.chauffeur = chauffeur;
    }
}
