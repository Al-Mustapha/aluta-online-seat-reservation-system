package com.example.aluta_online_seat_reservation_system.Authentication;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/")
@Slf4j
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AuthenticateUser {

    @Autowired
   private AuthenticationManager authenticationManager;

    public final JwtUtils jwtUtils;

    public final CustomService customService;

    @PostMapping("authenticate")
    public ResponseEntity<Result> authenticateUser(@RequestBody UserRequest userRequest){

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userRequest.getUsername(), userRequest.getPassword()));
        }
        catch (UsernameNotFoundException e){
            e.getMessage();
        }

        UserDetails user = (UserDetails) customService.loadUserByUsername(userRequest.getUsername());

       String token = jwtUtils.generateToken(userRequest.getUsername());

       if (token.equals("")){
//        return ResponseEntity.ok(new UserNotFoundException(""));
        return null;
       }
       else {
           var claims = jwtUtils.extractAllClaims(token);
           String role = claims.get("role").toString();
           String userId = claims.get("userId").toString();
           Result result =
                   new Result(token, role, userId);
           return ResponseEntity.ok(result);
       }
    }

    @PostMapping("extractClaims/{token}")
    @ResponseBody
    public Claims extractClaimsUsingToken(@PathVariable("token") String token){
        return jwtUtils.extractAllClaims(token);
    }

    @GetMapping("allUsersList")
    public Integer allUsersList(){
        return customService.findAllUsers();
    }

}
