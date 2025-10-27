package com.example.aluta_online_seat_reservation_system.Student;


import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Security.UserRole;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student implements UserDetails {

    @Id
    private String registrationNumber;
    @Column(nullable = false, length = 20)
    private String firstname;
    @Column(nullable = true, length = 20)
    private String middlename;
    @Column(nullable = false, length = 20)
    private String lastname;
    @Column(nullable = false, length = 20)
    private String dateOfBirth;
    @Column(nullable = false, length = 100)
    private String email;
    @Column(nullable = false, length = 20)
    private String faculty;
    @Column(nullable = false, length = 20)
    private String department;
    @Column(nullable = false, length = 20)
    private Integer level;
    @Column(nullable = false, length = 20)
    private String username;
    @Column(nullable = false, length = 200)
    private String password;
    @Column(nullable = false, length = 200)
    private String confirmPassword;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private boolean enabled = false;

    @PrePersist
    protected void onCreate() {
        if (this.registrationNumber == null) {
            this.registrationNumber = generateDefaultRegistrationNumber();
        }
    }
    private String generateDefaultRegistrationNumber() {
        return "REG-" + (int)(Math.random() * 10000);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
