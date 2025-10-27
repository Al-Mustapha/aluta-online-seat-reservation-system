package com.example.aluta_online_seat_reservation_system.Chauffeur;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chauffeur/v1/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ChauffeurController {

    private final ChauffeurService chauffeurService;

    @PostMapping("createAccount")
    public String createAccount(@RequestBody Chauffeur chauffeur){
        return chauffeurService.createAccount(chauffeur);
    }

    @GetMapping("viewProfile/{chauffeurNumber}")
    public Chauffeur viewProfile(@PathVariable("chauffeurNumber") String chauffeurNumber){
        return chauffeurService.viewProfile(chauffeurNumber);
    }

    @PutMapping("editProfile/{chauffeurNumber}")
    public String editProfile(@PathVariable("chauffeurNumber") String chauffeurNumber,
                              @RequestBody ChauffeurUpdateModel chauffeurUpdateModel){
        return chauffeurService.editProfile(chauffeurNumber, chauffeurUpdateModel);
    }

    @DeleteMapping("deleteProfile/{chauffeurNumber}")
    public String deleteProfile(@PathVariable("chauffeurNumber") String chauffeurNumber){
        return chauffeurService.deleteProfile(chauffeurNumber);
    }

    @GetMapping("findAllChauffeur")
    public List<Chauffeur> findAllChauffeur(){
     return chauffeurService.findAllChauffeur();
    }

    @GetMapping("verifyAccount")
    public String verifyAccount(@RequestParam("token") String token){
        return chauffeurService.verifyAccount(token);
    }

}
