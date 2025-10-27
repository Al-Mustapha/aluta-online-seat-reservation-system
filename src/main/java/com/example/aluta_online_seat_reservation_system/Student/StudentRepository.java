package com.example.aluta_online_seat_reservation_system.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    Student findByRegistrationNumber(String registrationNumber);

    void deleteByRegistrationNumber(String registrationNumber);

    Student findByUsername(String username);
}
