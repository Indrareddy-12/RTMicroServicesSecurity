package com.example.SecurityService.jwtUtilPackage;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${jwt.secret-key}")
   private String secreteKey;

  public Claims extractAllClaims(String token){

      return Jwts.parserBuilder().
              setSigningKey(getSignKey())
              .build()
              .parseClaimsJws(token).getBody();

  }

  public <T> T extractClaim(String token, Function<Claims,T> functionResolver){

      Claims claims=extractAllClaims(token);

      return functionResolver.apply(claims);

  }

  public String extractName(String token){

      return extractClaim(token,Claims::getSubject);

  }

  public String generateToken(UserDetails userDetails){

      HashMap<String ,Object > claims=new HashMap<>();

      claims.put("Token-Type","ActiveToken");
      claims.put("ROLE",userDetails.getAuthorities());

      return Jwts.builder()
              .setClaims(claims)
              .setSubject(userDetails.getUsername())
              .setIssuedAt(new Date())
              .setExpiration(Date.from(Instant.now().plus(30,ChronoUnit.MINUTES)))
              .signWith(getSignKey(), SignatureAlgorithm.HS256)
              .compact();
  }

    public String generateRefreshToken(UserDetails userDetails){

        HashMap<String ,Object > claims=new HashMap<>();

        claims.put("Token-Type","RefreshToken");
        claims.put("ROLE",userDetails.getAuthorities());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .setExpiration(Date.from(Instant.now().plus(15, ChronoUnit.DAYS)))
                .compact();
    }

    public boolean validateToken(String token){

        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSignKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }

    }
    public String getTokenType(String token){

      return extractClaim(token,Claims->Claims.get("Token-Type", String.class));

    }

    public Key getSignKey(){

      byte[] decode = Decoders.BASE64.decode(secreteKey);

      return Keys.hmacShaKeyFor(decode);

  }

}
