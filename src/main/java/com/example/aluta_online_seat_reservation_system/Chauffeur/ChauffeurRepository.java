package com.example.aluta_online_seat_reservation_system.Chauffeur;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChauffeurRepository extends JpaRepository<Chauffeur, String> {
    void deleteByChauffeurNumber(String chauffeurNumber);

    Chauffeur findByChauffeurNumber(String chauffeurNumber);

    Chauffeur findByUsername(String username);
}
