package com.example.aluta_online_seat_reservation_system.Authentication;

import com.google.common.collect.Sets;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.example.aluta_online_seat_reservation_system.Authentication.UserPermissions.*;

public enum UserRole {

    STUDENT(Sets.newHashSet(
            STUDENT_READ,
            STUDENT_WRITE,
            STUDENT_UPDATE,
            STUDENT_DELETE,
            BUS_READ
    )),
    STAFF(Sets.newHashSet(
            STAFF_READ,
            STAFF_WRITE,
            STAFF_UPDATE,
            STAFF_DELETE,
            BUS_READ
    )
    ),

    CHAUFFEUR(Sets.newHashSet(
            CHAUFFEUR_READ,
            CHAUFFEUR_WRITE,
            CHAUFFEUR_UPDATE,
            CHAUFFEUR_DELETE,
            BUS_READ,
            BUS_UPDATE
    )
    ),
    ADMIN(
            Sets.newHashSet(
            STUDENT_READ,
            STUDENT_WRITE,
            STUDENT_UPDATE,
            STUDENT_DELETE,

                    CHAUFFEUR_READ,
                    CHAUFFEUR_WRITE,
                    CHAUFFEUR_UPDATE,
                    CHAUFFEUR_DELETE,
                    BUS_READ,
                    BUS_WRITE,
                    BUS_UPDATE,
                    BUS_DELETE
            )
    );

    private final Set<UserPermissions> permissionsSet;

    UserRole(Set<UserPermissions> permissionsSet) {
        this.permissionsSet = permissionsSet;
    }

    public Set<UserPermissions> getPermissionsSet(){
        return permissionsSet;
    }

    public List<SimpleGrantedAuthority> getAuthorities(){
        List perms = getPermissionsSet().stream()
                .map(permissions -> new SimpleGrantedAuthority(permissions.name()))
                .collect(Collectors.toList());
        perms.add(new SimpleGrantedAuthority("ROLE_" + this.name()));

        return perms;
    }
}
