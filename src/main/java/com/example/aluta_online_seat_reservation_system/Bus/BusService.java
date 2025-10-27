package com.example.aluta_online_seat_reservation_system.Bus;

import com.example.aluta_online_seat_reservation_system.Authentication.BookingStatus;
import com.example.aluta_online_seat_reservation_system.Authentication.BusStatus;
import com.example.aluta_online_seat_reservation_system.Authentication.JwtUtils;
import com.example.aluta_online_seat_reservation_system.Booking.Booking.Booking;
import com.example.aluta_online_seat_reservation_system.Booking.Booking.BookingRepository;
import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurRepository;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Staff.StaffRepository;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.example.aluta_online_seat_reservation_system.Student.StudentRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BusService {

    private final BusRepository busRepository;

    private final StudentRepository studentRepository;

    private final StaffRepository staffRepository;

    private final JwtUtils jwtUtils;

    private final ChauffeurRepository chauffeurRepository;

    private final BookingRepository bookingRepository;

    public String createBus(Bus bus) {
        bus.setBusStatus(BusStatus.upcoming);
        busRepository.save(bus);
        return "Bus created successfully.";
    }

    public Bus viewBus(Integer busNumber) {
        return busRepository.findBusByBusNumber(busNumber);
    }

    public String editBus(Integer busNumber, BusUpdateModel busUpdateModel) {

        Bus bus = busRepository.findBusByBusNumber(busNumber);
        bus.setBusCapacity(busUpdateModel.getBusCapacity());
        bus.setVacancy(busUpdateModel.getVacancy());
        bus.setAvailable(busUpdateModel.isAvailable());
        bus.setCampusAvailable(busUpdateModel.getCampusAvailable());
        bus.setChauffeur(busUpdateModel.getChauffeur());
        busRepository.save(bus);
        return "Bus Updated.";
    }

    public String deleteBus(Integer busNumber) {
        busRepository.deleteBusByBusNumber(busNumber);
        return "Bus deleted successfully.";
    }

    public List<Bus> viewAllBuses() {
        return busRepository.findAll();
    }

    public List<Bus> viewAvailableBuses() {
        return busRepository.findBusesByAvailable(true);
    }

    public Bus bookABus(Integer busNumber, HttpServletRequest httpServletRequest) {

        Bus bus =
                busRepository.findBusByBusNumber(busNumber);

        String header = httpServletRequest.getHeader("Authorization");
        String token = header.substring(7);

        String username =
                jwtUtils.extractUsername(token);

        Student student =
                studentRepository.findByUsername(username);
        Staff staff =
                staffRepository.findByUsername(username);

//            bus.addStudent(student);
//            bus.addStaff(staff);

        bus.setVacancy(bus.getVacancy().intValue()-1);

        if (bus.getVacancy().intValue() == 0) {
            bus.setAvailable(false);
        }
        return busRepository.save(bus);
    }

    public List<Bus> viewStudentBookings(HttpServletRequest httpServletRequest) {

        String header = httpServletRequest.getHeader("Authorization");
        String token = header.substring(7);

        String username =
                jwtUtils.extractUsername(token);

        Student student =
                studentRepository.findByUsername(username);
        return null;
    }

    public List<Bus> viewStaffBookings(HttpServletRequest httpServletRequest) {
        String header = httpServletRequest.getHeader("Authorization");
        String token = header.substring(7);

        String username =
                jwtUtils.extractUsername(token);

        Staff staff =
                staffRepository.findByUsername(username);
        return null;
    }

    public String updateBusArrival(Integer busNumber,
                                   ChauffeurBusUpdateModel chauffeurBusUpdateModel,
                                   HttpServletRequest httpServletRequest) {
        String header = httpServletRequest.getHeader("Authorization");
        String token = header.substring(7);

        String username =
                jwtUtils.extractUsername(token);

        Chauffeur chauffeur =
                chauffeurRepository.findByUsername(username);

        Bus bus =
                busRepository.findBusByBusNumber(busNumber);
        bus.setAvailable(chauffeurBusUpdateModel.isAvailable());
        bus.setBusStatus(BusStatus.upcoming);
        bus.setChauffeur(chauffeur);
        bus.setCampusAvailable(chauffeurBusUpdateModel.getCampusAvailable());
        bus.setDepartureTime(chauffeurBusUpdateModel.getDepartureTime());
        bus.setArrivalTime(chauffeurBusUpdateModel.getArrivalTime());
        busRepository.save(bus);
        return "Action Completed";
    }

    @Scheduled(cron = "0 0 * * * ?")
    public void completeBusTrips(){
        LocalDateTime currentTime = LocalDateTime.now();

        List<Bus> completedBuses =
                busRepository.findCompletedBuses(currentTime);

        for (Bus bus: completedBuses) {
            List<Booking> bookings =
                    bookingRepository.findBookingsByBuses(bus);
            for (Booking booking: bookings) {
                booking.setBookingStatus(BookingStatus.completed);
                bookingRepository.save(booking);
            }

            bus.setBusStatus(BusStatus.completed);
            busRepository.save(bus);
        }

    }
}
