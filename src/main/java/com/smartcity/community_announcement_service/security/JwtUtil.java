package com.smartcity.community_announcement_service.security;


import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;

public class JwtUtil {

    public static String extractOid(String token) {
        DecodedJWT jwt = JWT.decode(token);
        return jwt.getClaim("oid").asString();
    }
}

