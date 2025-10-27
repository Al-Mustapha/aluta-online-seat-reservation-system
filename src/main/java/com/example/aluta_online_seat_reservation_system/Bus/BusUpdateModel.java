package com.example.aluta_online_seat_reservation_system.Bus;

import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import lombok.Data;

@Data
public class BusUpdateModel {
    private Integer busCapacity;
    private Integer vacancy;
    private boolean available;
    private String campusAvailable;
    private Chauffeur chauffeur;
}
