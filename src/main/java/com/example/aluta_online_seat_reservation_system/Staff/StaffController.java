package com.example.aluta_online_seat_reservation_system.Staff;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff/v1/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class StaffController {

    private final StaffService staffService;

    @PostMapping("createAccount")
    public String createAccount(@RequestBody Staff staff){
        return staffService.createAccount(staff);
    }

    @GetMapping("viewProfile/{staffNumber}")
    public Staff viewProfile(@PathVariable("staffNumber") String staffNumber){
        return staffService.viewProfile(staffNumber);
    }

    @PutMapping("editProfile/{staffNumber}")
    public String editProfile(@PathVariable("staffNumber") String staffNumber,
                              @RequestBody StaffUpdateModel staffUpdateModel){
        return staffService.editProfile(staffNumber, staffUpdateModel);
    }

    @DeleteMapping("deleteProfile/{staffNumber}")
    public String deleteProfile(@PathVariable("staffNumber") String staffNumber){
        return staffService.deleteProfile(staffNumber);
    }

    @GetMapping("findAllStaff")
    public List<Staff> findAllStaff(){
        return staffService.findAllStaff();
    }

    @GetMapping("verifyAccount")
    public String verifyAccount(@RequestParam("token") String token){
        return staffService.verifyAccount(token);
    }

}
