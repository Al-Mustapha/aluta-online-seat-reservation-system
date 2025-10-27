package com.example.aluta_online_seat_reservation_system.Bus;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bus/v1/")
@CrossOrigin(origins = "http://localhost:3000")
public class BusController {

    private final BusService busService;

    @PostMapping("createBus")
//    @PreAuthorize("hasRole('ADMIN')")
    public String createBus(@RequestBody Bus bus){
        return busService.createBus(bus);
    }

    @GetMapping("viewBus/{busNumber}")
//    @PreAuthorize("hasAnyRole('ADMIN','STUDENT','CHAUFFEUR','STAFF')")
    public Bus viewBus(@PathVariable("busNumber") Integer busNumber){
        return busService.viewBus(busNumber);
    }

    @GetMapping("viewAllBuses")
    public List<Bus> viewAllBuses(){
        return busService.viewAllBuses();
    }

    @GetMapping("viewAvailableBuses")
    public List<Bus> viewAvailableBuses(){
        return busService.viewAvailableBuses();
    }

    @PutMapping("editBus/{busNumber}")
    public String editBus(@PathVariable("busNumber") Integer busNumber,
                              @RequestBody BusUpdateModel busUpdateModel){
        return busService.editBus(busNumber, busUpdateModel);
    }
    @DeleteMapping("deleteBus/{busNumber}")
//    @PreAuthorize("hasRole('ADMIN')")
    public String deleteBus(@PathVariable("busNumber") Integer busNumber){
        return busService.deleteBus(busNumber);
    }

    @PutMapping("bookABus/{busNumber}")
    public Bus bookABus(@PathVariable("busNumber") Integer busNumber,
                        HttpServletRequest httpServletRequest
                        ){
        return busService.bookABus(busNumber, httpServletRequest);
    }

    @GetMapping("viewStudentBookings")
    public List<Bus> viewStudentBookings(HttpServletRequest httpServletRequest){
        return busService.viewStudentBookings(httpServletRequest);
    }

    @GetMapping("viewStaffBookings")
    public List<Bus> viewStaffBookings(HttpServletRequest httpServletRequest){
        return busService.viewStaffBookings(httpServletRequest);
    }

    @PutMapping("updateBusArrival/{busNumber}")
    public String updateBusArrival(@PathVariable("busNumber") Integer busNumber,
                                   @RequestBody ChauffeurBusUpdateModel chauffeurBusUpdateModel,
                                   HttpServletRequest httpServletRequest){
        return busService.updateBusArrival(busNumber, chauffeurBusUpdateModel, httpServletRequest);
    }


}
