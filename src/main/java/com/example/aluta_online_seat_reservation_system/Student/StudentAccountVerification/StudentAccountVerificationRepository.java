package com.example.aluta_online_seat_reservation_system.Student.StudentAccountVerification;

import com.example.aluta_online_seat_reservation_system.Student.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentAccountVerificationRepository extends JpaRepository<StudentAccountVerification, Long> {
    StudentAccountVerification findByToken(String token);

    StudentAccountVerification findStudentAccountVerificationByStudent(Student student);
}
