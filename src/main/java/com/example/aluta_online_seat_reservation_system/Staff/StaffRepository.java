package com.example.aluta_online_seat_reservation_system.Staff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String> {
    void deleteByStaffNumber(String staffNumber);

    Staff findByStaffNumber(String staffNumber);

    Staff findByUsername(String username);
}
