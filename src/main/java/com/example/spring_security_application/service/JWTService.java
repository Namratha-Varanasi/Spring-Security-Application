package com.example.spring_security_application.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.impl.lang.Function;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.parameters.P;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {

    @Value("${jwt.secret}")
    private String secretKeyString;

    public String generateToken(String username) {

        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + (30 * 60 * 1000)))
                .and()
                .signWith(getSecretKey1())
                .compact();

    }

    //Approach 2 - Stoe the SecretKey string in Application Property file and store the actual value in
    // AWS Secrets Manager and then refer so we will use the same Secret key for all users everytime
    public SecretKey getSecretKey1() {
        System.out.println(secretKeyString);
        byte[] secretKeyByte = Decoders.BASE64.decode(secretKeyString);
        return Keys.hmacShaKeyFor(secretKeyByte);
    }

    // Approach 1 Generating Secret key for every login for every user-Not advisable as
    //Secret key would be forvery lost
    public Key getSecretKey() {
        String secretKeyString;

        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
            SecretKey sk = keyGen.generateKey();
            secretKeyString = Base64.getEncoder().encodeToString(sk.getEncoded());
            System.out.println(secretKeyString);
            return sk;

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }


    }

    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Generic claim extractor
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Parses the token and returns all claims
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSecretKey1())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
            final String username = extractUserName(token);
            return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

}
