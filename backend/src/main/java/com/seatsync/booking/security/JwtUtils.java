package com.seatsync.booking.security;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
@Component
public class JwtUtils {
    
    @Value("${jwt.secret}")
private String secret;

@Value("${jwt.expiration}")
private long expiration;

private SecretKey getSigningKey(){
    
    return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
}

public String generateToken(String email){
    
   return Jwts.builder()
    .subject(email)
    .issuedAt(new Date())
    .expiration(new Date(System.currentTimeMillis() + expiration))
    .signWith(getSigningKey())
    .compact();
}

public String extractEmail(String token){
  return Jwts.parser()
    .verifyWith(getSigningKey())
    .build()
    .parseSignedClaims(token)
    .getPayload()
    .getSubject();
}

public boolean validateToken(String token){
  try{
    Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token);
     return true;
}catch (JwtException | IllegalArgumentException e) {
    return false;
}
}
}
