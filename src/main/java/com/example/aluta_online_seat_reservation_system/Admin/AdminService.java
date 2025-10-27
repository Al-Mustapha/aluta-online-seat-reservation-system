package com.example.aluta_online_seat_reservation_system.Admin;

import com.example.aluta_online_seat_reservation_system.Security.UserRole;
import com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification.StaffAccountVerification;
import com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification.StaffAccountVerificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.UUID;

import static com.example.aluta_online_seat_reservation_system.Security.UserRole.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminService {

    private final AdminRepository adminRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    public String createAccount(Admin admin) {

        admin.setRole(ADMIN);
        admin.setEnabled(true);
        admin.setPassword(bCryptPasswordEncoder.encode(admin.getPassword()));
        adminRepository.save(admin);
        return "Account successfully created.";
    }

    public Admin viewProfile(Integer id) {
        return adminRepository.findById(id).get();
    }

    public String editProfile(Integer id, Admin admin) {
        Admin admin1 = adminRepository.findById(id).get();
        BeanUtils.copyProperties(admin, admin1);
        admin1.setRole(ADMIN);
        adminRepository.save(admin1);
        return "Profile Updated.";
    }

    public String deleteProfile(Integer id) {
        adminRepository.deleteById(id);
        return "Admin deleted successfully.";
    }
}
