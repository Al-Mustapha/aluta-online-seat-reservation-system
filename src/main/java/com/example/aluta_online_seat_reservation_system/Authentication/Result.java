package com.example.aluta_online_seat_reservation_system.Authentication;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Result {
    private String token;
    private String role;
    private String userId;
}
