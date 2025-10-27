package com.example.aluta_online_seat_reservation_system.Admin;


import com.example.aluta_online_seat_reservation_system.Security.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Admin implements UserDetails {

    @Id
    @SequenceGenerator(
            name = "generator",
            sequenceName = "generator",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "generator"
    )
    private Integer id;
    @Column(nullable = false, length = 20)
    private String firstname;
    @Column(nullable = true, length = 20)
    private String middlename;
    @Column(nullable = false, length = 20)
    private String lastname;
    @Column(nullable = false, length = 50)
    private String email;
    @Column(nullable = false, length = 20)
    private String username;
    @Column(nullable = false, length = 200)
    private String password;
    @Enumerated(EnumType.STRING)
    private UserRole role;

    private boolean enabled = false;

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
