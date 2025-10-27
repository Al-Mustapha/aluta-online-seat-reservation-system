package com.example.aluta_online_seat_reservation_system.Staff;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class StaffUpdateModel {

    private String firstname;
    private String middlename;
    private String lastname;
    private String dateOfBirth;

}
