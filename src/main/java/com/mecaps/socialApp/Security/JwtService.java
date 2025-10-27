package com.mecaps.socialApp.Security;

import java.util.Date;

public class JwtService {
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }
public String extractRole(String token){
        return extractAllClaims(token).get("role",String.class);
}
    public boolean  isTokenValid(String token) {
        Claims claims = extractAllClaims(token);
        return claims.getExpiration().after(new Date());
    }
}
