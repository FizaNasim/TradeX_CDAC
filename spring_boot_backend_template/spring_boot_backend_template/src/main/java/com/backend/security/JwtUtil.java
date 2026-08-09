package com.backend.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.backend.entities.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {


	private static final String SECRET =
	        "TradeXSecretKeyTradeXSecretKeyTradeX123456";


    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());


    private final long EXPIRATION = 
            1000 * 60 * 60 * 24;



    // Generate Token with Role

    public String generateToken(User user) {


        return Jwts.builder()

                .setSubject(user.getEmail())

                .claim("role", user.getRole().name())

                .setIssuedAt(new Date())

                .setExpiration(
                    new Date(System.currentTimeMillis() + EXPIRATION)
                )

                .signWith(key, SignatureAlgorithm.HS256)

                .compact();

    }




    public String extractUsername(String token) {

        return extractClaims(token).getSubject();

    }



    public String extractRole(String token) {

        return extractClaims(token)
                .get("role", String.class);

    }




    public boolean validateToken(String token, String email) {

        return email.equals(extractUsername(token))
                &&
                !extractClaims(token)
                .getExpiration()
                .before(new Date());

    }




    private Claims extractClaims(String token) {

        return Jwts.parserBuilder()

                .setSigningKey(key)

                .build()

                .parseClaimsJws(token)

                .getBody();

    }

}