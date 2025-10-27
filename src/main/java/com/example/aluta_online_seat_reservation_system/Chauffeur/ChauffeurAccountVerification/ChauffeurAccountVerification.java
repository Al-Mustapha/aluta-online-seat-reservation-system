package com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurAccountVerification;

import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Calendar;
import java.util.Date;

@Entity
@Data
public class ChauffeurAccountVerification {

    @SequenceGenerator(
            name = "idGenerator",
            sequenceName = "idGenerator",
            initialValue = 1,
            allocationSize = 1
    )

    @Id
    @GeneratedValue(
            generator = "idGenerator"
    )
    private Long id;
    @Column(nullable = false)
    private String token;
    @Column(nullable = false)
    private Date expirationTime;

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "staffNumber",
            nullable = false
    )
    private Chauffeur chauffeur;

    public ChauffeurAccountVerification(
                                      String token, Date expirationTime, Chauffeur chauffeur) {
        this.token = token;
        this.expirationTime = calculateExpirationTime();
        this.chauffeur = chauffeur;
    }

    private Date calculateExpirationTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime());
        calendar.add(calendar.MINUTE, 10);
        return new Date(calendar.getTime().getTime());
    }

    public ChauffeurAccountVerification(String token, Chauffeur chauffeur) {
        this.token = token;
        this.chauffeur = chauffeur;
        this.expirationTime = calculateExpirationTime();
    }

    public ChauffeurAccountVerification() {
    }
}
