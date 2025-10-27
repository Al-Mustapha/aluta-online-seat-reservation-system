package com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification;

import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.example.aluta_online_seat_reservation_system.Student.StudentAccountVerification.StudentAccountVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffAccountVerificationRepository extends JpaRepository<StaffAccountVerification, Long> {
    StaffAccountVerification findByToken(String token);

    StaffAccountVerification findStaffAccountVerificationByStaff(Staff staff);
}
