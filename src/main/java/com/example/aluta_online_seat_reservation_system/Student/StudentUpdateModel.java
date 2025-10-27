package com.example.aluta_online_seat_reservation_system.Student;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class StudentUpdateModel {
    private String firstname;
    private String middlename;
    private String lastname;
    private String dateOfBirth;
    private String faculty;
    private String department;
    private Integer level;
}
