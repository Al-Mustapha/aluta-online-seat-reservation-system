package com.example.aluta_online_seat_reservation_system.Authentication;

import com.example.aluta_online_seat_reservation_system.Admin.AdminRepository;
import com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurRepository;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Staff.StaffRepository;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.example.aluta_online_seat_reservation_system.Student.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CustomService implements UserDetailsService {

    private final StudentRepository studentRepository;
    private final AdminRepository adminRepository;

    private final StaffRepository staffRepository;

    private final ChauffeurRepository chauffeurRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails userDetails = null;

        if (studentRepository.findByUsername(username) != null && studentRepository.findByUsername(username).isEnabled()) {
            userDetails = studentRepository.findByUsername(username);;
        }
        else if (adminRepository.findByUsername(username) != null && adminRepository.findByUsername(username).isEnabled()) {
            userDetails = adminRepository.findByUsername(username);;
        }

        else if (chauffeurRepository.findByUsername(username) != null && chauffeurRepository.findByUsername(username).isEnabled()) {
            userDetails = chauffeurRepository.findByUsername(username);;
        }

        else if (staffRepository.findByUsername(username) != null && staffRepository.findByUsername(username).isEnabled()) {
            userDetails = staffRepository.findByUsername(username);;
        }

        return userDetails;
    }

    public Integer findAllUsers() {
        List<Student> students =
                studentRepository.findAll();
        List<Staff> staff =
                staffRepository.findAll();
        return null;
    }
}
