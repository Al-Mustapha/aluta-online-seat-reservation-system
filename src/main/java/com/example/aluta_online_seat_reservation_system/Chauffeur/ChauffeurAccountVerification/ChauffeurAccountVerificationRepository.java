package com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurAccountVerification;

import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChauffeurAccountVerificationRepository extends JpaRepository<ChauffeurAccountVerification, Long> {
    ChauffeurAccountVerification findByToken(String token);

    ChauffeurAccountVerification findByChauffeur(Chauffeur chauffeur);
}
