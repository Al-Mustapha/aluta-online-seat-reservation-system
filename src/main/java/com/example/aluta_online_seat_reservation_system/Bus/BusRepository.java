package com.example.aluta_online_seat_reservation_system.Bus;

import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BusRepository extends JpaRepository<Bus, Integer> {
    void deleteBusByBusNumber(Integer busNumber);
    Bus findBusByBusNumber(Integer busNumber);
    List<Bus> findBusesByAvailable(boolean available);

    Bus findBusByChauffeur(Chauffeur chauffeur);

    @Query("SELECT b FROM Bus b WHERE b.arrivalTime <= :currentTime AND b.busStatus='in_progress'")
    List<Bus> findCompletedBuses(LocalDateTime currentTime);

//    List<Bus> findBusesByStudents(Student students);
//    List<Bus> findBusesByStaff(Staff staff);
}
