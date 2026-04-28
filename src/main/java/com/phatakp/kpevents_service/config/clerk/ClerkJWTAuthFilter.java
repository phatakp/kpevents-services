package com.phatakp.kpevents_service.config.clerk;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.phatakp.kpevents_service.config.AppProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.security.PublicKey;
import java.util.Base64;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ClerkJWTAuthFilter extends OncePerRequestFilter {

    private final AppProperties appProperties;
    private final ClerkJwksProvider clerkJwksProvider;

    @SneakyThrows
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {


        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);
        String[] chunks = token.split("\\.");
        String headerJson = new String(Base64.getUrlDecoder().decode(chunks[0]));
        ObjectMapper mapper = new ObjectMapper();
        JsonNode headerNode = mapper.readTree(headerJson);
        String kid = headerNode.get("kid").asText();

        // get correct public key
        PublicKey publicKey = null;
        publicKey = clerkJwksProvider.getPublicKey(kid);


        //Verify token
        Claims claims = Jwts
                .parser()
                .verifyWith(publicKey)
                .clockSkewSeconds(60)
                .requireIssuer(appProperties.getClerkIssuer())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        String clerkUserId = claims.getSubject();

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                clerkUserId, null, List.of(
                new SimpleGrantedAuthority("ROLE_ADMIN")

        )
        );
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authToken);
        filterChain.doFilter(request, response);


    }
}


