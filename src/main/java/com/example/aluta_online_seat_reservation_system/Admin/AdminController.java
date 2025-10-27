package com.example.aluta_online_seat_reservation_system.Admin;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/v1/")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("createAccount")
    public String createAccount(@RequestBody Admin admin){
        return adminService.createAccount(admin);
    }

    @GetMapping("viewProfile/{id}")
    public Admin viewProfile(@PathVariable("id") Integer id){
        return adminService.viewProfile(id);
    }

    @PutMapping("editProfile/{id}")
    public String editProfile(@PathVariable("id") Integer id,
                              @RequestBody Admin admin){
        return adminService.editProfile(id, admin);
    }

    @DeleteMapping("deleteProfile/{id}")
    public String deleteProfile(@PathVariable("id") Integer id){
        return adminService.deleteProfile(id);
    }

}
