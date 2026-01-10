package com.smartcity.community_announcement_service.security;


import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;

public class JwtUtil {

    public static String extractOid(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            String oid = jwt.getClaim("oid").asString();
            if (oid == null) {
                System.err.println(">>> JwtUtil - 'oid' claim is null in token");
                // Try alternative claims
                String sub = jwt.getClaim("sub").asString();
                if (sub != null) {
                    System.out.println(">>> JwtUtil - Using 'sub' claim instead: " + sub);
                    return sub;
                }
                throw new IllegalArgumentException("Token does not contain 'oid' or 'sub' claim");
            }
            return oid;
        } catch (Exception e) {
            System.err.println(">>> JwtUtil - Error decoding token: " + e.getMessage());
            e.printStackTrace();
            throw new IllegalArgumentException("Invalid token format: " + e.getMessage(), e);
        }
    }
}

