package com.example.aluta_online_seat_reservation_system.Staff;


import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Security.UserRole;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Staff implements UserDetails {

    @Id
    private String staffNumber;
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
        if (this.staffNumber == null) {
            this.staffNumber = generateDefaultStaffNumber();
        }
    }
    private String generateDefaultStaffNumber() {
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
        return enabled;
    }
}
