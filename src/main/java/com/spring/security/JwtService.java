package com.spring.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;


import java.security.Key;
import java.util.Date;
import java.util.HashMap;

@Service
public class JwtService {

    public static final String SECRET= "adgrgosmekfnboeeisjgootkreodjmvldoj";

    public String generateToken(String username, String role){
        HashMap<String, Object> claims=new HashMap<>();
        claims.put("Role", role);
       return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+ 1000*60*30))
                .addClaims(claims)
                .signWith(getSingnedKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSingnedKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public Claims verifySignatureAndExtractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSingnedKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token){
        return verifySignatureAndExtractClaims(token).getSubject();
    }

    public Date getExpiration(String token){
        return verifySignatureAndExtractClaims(token).getExpiration();
    }

    public boolean isTokenExpired(String token){
        return getExpiration(token).before(new Date());
    }
}
