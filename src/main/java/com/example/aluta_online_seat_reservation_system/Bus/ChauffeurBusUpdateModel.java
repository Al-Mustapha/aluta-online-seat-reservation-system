package com.example.aluta_online_seat_reservation_system.Bus;

import com.example.aluta_online_seat_reservation_system.Authentication.BusStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import org.springframework.cglib.core.Local;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ChauffeurBusUpdateModel {

    private boolean available;
    private String campusAvailable;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
}
