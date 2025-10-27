package com.example.aluta_online_seat_reservation_system.Authentication;

import com.example.aluta_online_seat_reservation_system.Admin.Admin;
import com.example.aluta_online_seat_reservation_system.Admin.AdminRepository;
import com.example.aluta_online_seat_reservation_system.Chauffeur.Chauffeur;
import com.example.aluta_online_seat_reservation_system.Chauffeur.ChauffeurRepository;
import com.example.aluta_online_seat_reservation_system.Staff.Staff;
import com.example.aluta_online_seat_reservation_system.Staff.StaffRepository;
import com.example.aluta_online_seat_reservation_system.Student.Student;
import com.example.aluta_online_seat_reservation_system.Student.StudentRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import static com.example.aluta_online_seat_reservation_system.Authentication.UserRole.*;

@Component
@RequiredArgsConstructor
public class JwtUtils {

    private final StudentRepository studentRepository;
    private final AdminRepository adminRepository;

    private final StaffRepository staffRepository;
    private final ChauffeurRepository chauffeurRepository;
    public final CustomService customService;
    private String jwtSignKey = "secretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecretsecret";

    public String extractUsername(String token){
        return extractAllClaims(token).getSubject();
    }

    public java.util.Date extractExpiration(String token){
        return (java.util.Date) extractClaim(token, Claims::getExpiration);
    }

    public boolean hasClaims(String token, String claimName){
        final Claims claims = extractAllClaims(token);
        return claims.get(claimName)!= null;
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    public Claims extractAllClaims(String token) {
        Claims body = Jwts.parser().setSigningKey(getSignInKey()).parseClaimsJws(token).getBody();
        return body;
    }
    public String createToken(Map<String, Object> claims, String subject){
        UserDetails user = customService.loadUserByUsername(subject);
        String username = user.getUsername();
        String userId = null;

        Optional<Student> student =
                Optional.ofNullable(studentRepository.findByUsername(username));

        Optional<Admin> admin =
                Optional.ofNullable(adminRepository.findByUsername(username));

        Optional<Chauffeur> chauffeur =
                Optional.ofNullable(chauffeurRepository.findByUsername(username));

        Optional<Staff> staff =
                Optional.ofNullable(staffRepository.findByUsername(username));

        UserRole role = null;

        if (student.isPresent()){
            role = valueOf(STUDENT.name());
            userId = student.get().getRegistrationNumber();
        }
        else if (staff.isPresent()){
            role = valueOf(STAFF.name());
            userId = String.valueOf(staff.get().getStaffNumber());
        }

        else if (chauffeur.isPresent()){
            role = valueOf(CHAUFFEUR.name());
            userId = String.valueOf(chauffeur.get().getChauffeurNumber());
        }

        else if (admin.isPresent()){
            role = valueOf(ADMIN.name());
            userId = String.valueOf(admin.get().getId());
        }

        String token = Jwts.builder()
                .setSubject(subject)
                .claim("Authorization", claims)
                .claim("authorities",user.getAuthorities())
                .claim("role", role)
                .claim("userId", userId)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + TimeUnit.HOURS.toMillis(24)))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
        return token;
    }
    public Boolean isTokenValid(String token, UserDetails userDetails){
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
    public String generateToken(String userDetails){
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, userDetails);
    }
    public Boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date(System.currentTimeMillis()));
    }

    private Key getSignInKey(){
        final byte[] keyBytes = Decoders.BASE64.decode(jwtSignKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
