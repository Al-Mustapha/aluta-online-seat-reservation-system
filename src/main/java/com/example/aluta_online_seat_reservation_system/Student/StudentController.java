package com.example.aluta_online_seat_reservation_system.Student;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.xml.sax.helpers.AttributeListImpl;

import java.util.List;

@RestController
@RequestMapping("/student/v1/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    private final StudentService studentService;

    @PostMapping("createAccount")
    public String createAccount(@RequestBody Student student){
        return studentService.createAccount(student);
    }

    @GetMapping("viewProfile/{registrationNumber}")
    public Student viewProfile(@PathVariable("registrationNumber") String registrationNumber){
        return studentService.viewProfile(registrationNumber);
    }

    @PutMapping("editProfile/{registrationNumber}")
    public String editProfile(@PathVariable("registrationNumber") String registrationNumber,
                              @RequestBody StudentUpdateModel studentUpdateModel){
        return studentService.editProfile(registrationNumber, studentUpdateModel);
    }

    @DeleteMapping("deleteProfile/{registrationNumber}")
    public String deleteProfile(@PathVariable("registrationNumber") String registrationNumber){
        return studentService.deleteProfile(registrationNumber);
    }

    @GetMapping("findAllStudents")
    public List<Student> findAllStudents(){
        return studentService.findAllStudents();
    }

    @GetMapping("verifyAccount")
    public String verifyAccount(@RequestParam("token") String token){
        return studentService.verifyAccount(token);
    }

}
