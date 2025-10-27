package com.example.aluta_online_seat_reservation_system.Chauffeur;

import com.example.aluta_online_seat_reservation_system.Booking.Booking.Booking;
import com.example.aluta_online_seat_reservation_system.Booking.BookingPayment;
import com.example.aluta_online_seat_reservation_system.Bus.Bus;
import com.example.aluta_online_seat_reservation_system.Bus.BusRepository;
import com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurAccountVerification.ChauffeurAccountVerification;
import com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurAccountVerification.ChauffeurAccountVerificationRepository;
import com.example.aluta_online_seat_reservation_system.Security.UserRole;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Staff.StaffAccountVerification.StaffAccountVerification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import static com.example.aluta_online_seat_reservation_system.Security.UserRole.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChauffeurService {

    private final ChauffeurRepository chauffeurRepository;

    private final ChauffeurAccountVerificationRepository chauffeurAccountVerificationRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final BusRepository busRepository;

    public String createAccount(Chauffeur chauffeur) {

        if (chauffeur.getPassword().equals(chauffeur.getConfirmPassword())) {
            chauffeur.setPassword(bCryptPasswordEncoder.encode(chauffeur.getPassword()));
            chauffeur.setConfirmPassword(bCryptPasswordEncoder.encode(chauffeur.getConfirmPassword()));

            chauffeur.setRole(CHAUFFEUR);
            String token = UUID.randomUUID().toString();
            String link =
                    "http://localhost:8080/chauffeur/v1/verifyAccount?token=" + token;
            log.info("Click the link {} to verify your account", link);

            ChauffeurAccountVerification chauffeurAccountVerification =
                    new ChauffeurAccountVerification(token, chauffeur);
            chauffeurAccountVerificationRepository.save(chauffeurAccountVerification);
            return "Account created successfully.";
        }
        else {
            return "The passwords must be consistent.";
        }
    }

    public Chauffeur viewProfile(String chauffeurNumber) {
        return chauffeurRepository.findByChauffeurNumber(chauffeurNumber);
    }

    public String editProfile(String chauffeurNumber, ChauffeurUpdateModel chauffeurUpdateModel) {
        Chauffeur chauffeur = chauffeurRepository.findByChauffeurNumber(chauffeurNumber);
        chauffeur.setFirstname(chauffeurUpdateModel.getFirstname());
        chauffeur.setMiddlename(chauffeurUpdateModel.getMiddlename());
        chauffeur.setLastname(chauffeurUpdateModel.getLastname());
        chauffeur.setDateOfBirth(chauffeurUpdateModel.getDateOfBirth());
        chauffeurRepository.save(chauffeur);
        return "Profile Updated.";
    }

    public String deleteProfile(String chauffeurNumber) {
        Chauffeur chauffeur =
                chauffeurRepository.findByChauffeurNumber(chauffeurNumber);

        Bus bus =
                busRepository.findBusByChauffeur(chauffeur);

        ChauffeurAccountVerification chauffeurAccountVerification =
                chauffeurAccountVerificationRepository.findByChauffeur(chauffeur);

        if (!Objects.isNull(bus)) {
            bus.setChauffeur(null);
            busRepository.save(bus);
        }

        if (!Objects.isNull(chauffeurAccountVerification))
            chauffeurAccountVerificationRepository.delete(chauffeurAccountVerification);

        chauffeurRepository.delete(chauffeur);
        return "Chauffeur deleted successfully.";
    }

    public String verifyAccount(String token) {
        ChauffeurAccountVerification chauffeurAccountVerification =
                chauffeurAccountVerificationRepository.findByToken(token);

        Calendar calendar = Calendar.getInstance();

        if (token.equals("")){
            return "No token provided for verification";
        }

        if (chauffeurAccountVerification.getExpirationTime().getTime() - calendar.getTime().getTime() <= 0) {
            chauffeurAccountVerificationRepository.delete(chauffeurAccountVerification);
            return "Verification token expired. Verification failed";
        }

            Chauffeur chauffeur =
                    chauffeurAccountVerification.getChauffeur();
            chauffeur.setEnabled(true);
            chauffeurRepository.save(chauffeur);
            return "Account Verified.";
    }

    public List<Chauffeur> findAllChauffeur() {
        return chauffeurRepository.findAll();
    }
}
