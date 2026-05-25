package com.example.security.utils;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.Charset;
import java.util.Date;

@Component
public class JwtUtils {

    private String codeWord="kjhdfksfhskdfhsdkfhsdkfhsdkfhsdkfhsdkjfhsdkfhsdkfhdskfjdshf";
    private final Long Expiration=1000l*60;
    private SecretKey secretKey= Keys.hmacShaKeyFor(codeWord.getBytes(Charset.defaultCharset()));

    public String GenerateJwt(String email){
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+Expiration))
                .signWith(secretKey)
                .compact();
    }
    public String ExtractSubject(String token){

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
    public boolean ValidateJwt(String token){
        try{
            ExtractSubject(token);
            return true;
        }
        catch (Exception e) {
            return false;
        }
    }
}
