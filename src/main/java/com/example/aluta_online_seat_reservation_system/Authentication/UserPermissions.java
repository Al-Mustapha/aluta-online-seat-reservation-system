package com.example.aluta_online_seat_reservation_system.Authentication;

public enum UserPermissions {
    STUDENT_READ("student:read"),
    STUDENT_WRITE("student:write"),
    STUDENT_DELETE("student:delete"),
    STUDENT_UPDATE("student:update"),

    BUS_READ("bus:read"),
    BUS_WRITE("bus:write"),
    BUS_DELETE("bus:delete"),
    BUS_UPDATE("bus:update"),

    STAFF_READ("staff:read"),
    STAFF_WRITE("staff:write"),
    STAFF_DELETE("staff:delete"),
    STAFF_UPDATE("staff:update"),

    CHAUFFEUR_READ("chauffeur:read"),
    CHAUFFEUR_WRITE("chauffeur:write"),
    CHAUFFEUR_DELETE("chauffeur:delete"),
    CHAUFFEUR_UPDATE("chauffeur:update");
    private final String permissions;
    UserPermissions(String permissions) {
        this.permissions = permissions;
    }
}
