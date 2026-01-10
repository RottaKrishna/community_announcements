package com.smartcity.community_announcement_service.security;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class UserContextInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        String authHeader = request.getHeader("Authorization");
        String userType = request.getHeader("X-USER-TYPE");

        System.out.println(">>> Interceptor - Authorization header: " + (authHeader != null ? "present" : "null"));
        if (authHeader != null) {
            System.out.println(">>> Interceptor - Authorization header value: " + authHeader.substring(0, Math.min(50, authHeader.length())) + "...");
        }
        System.out.println(">>> Interceptor - X-USER-TYPE header: " + userType);

        if (authHeader != null) {
            try {
                String token;
                String trimmedHeader = authHeader.trim();
                
                // Check if it starts with "Bearer " (case-insensitive)
                if (trimmedHeader.toLowerCase().startsWith("bearer ")) {
                    // Extract token after "Bearer " prefix
                    int bearerIndex = trimmedHeader.toLowerCase().indexOf("bearer ");
                    token = trimmedHeader.substring(bearerIndex + 7).trim();
                    System.out.println(">>> Interceptor - Token extracted with Bearer prefix (length: " + token.length() + ")");
                } else {
                    // Assume the entire header value is the token (without Bearer prefix)
                    token = trimmedHeader;
                    System.out.println(">>> Interceptor - Token extracted without Bearer prefix (length: " + token.length() + ")");
                }

                String oid = JwtUtil.extractOid(token);
                System.out.println(">>> Interceptor - OID extracted: " + oid);

                UserContext context = new UserContext();
                context.setUserId(oid);
                context.setUserType(userType);

                UserContext.set(context);
                System.out.println(">>> Interceptor - UserContext set successfully");
            } catch (Exception e) {
                System.err.println(">>> Interceptor - Error extracting token/OID: " + e.getMessage());
                e.printStackTrace();
                // Don't set UserContext if token extraction fails
            }
        } else {
            System.out.println(">>> Interceptor - Authorization header missing");
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {
        UserContext.clear();
    }


}

