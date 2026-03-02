package com.sibusiso.api_gatway.filter;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.security.Key;

@Component
public class JwtGlobalFilter implements GlobalFilter {

    private static final String SECRET =
            "mysupersecretkeymysupersecretkey12";

    private static final Key key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    @Override
    public Mono<Void> filter(ServerWebExchange exchange,
                             GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // Allow auth routes
        if(path.startsWith("/auth")){
            return chain.filter(exchange);
        }

        String token = null;

        // ✅ Extract JWT from cookie
        if(exchange.getRequest().getCookies().containsKey("jwt")){
            token = exchange.getRequest()
                    .getCookies()
                    .getFirst("jwt")
                    .getValue();
        }

        if(token == null){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        try {

            // ✅ Validate JWT signature
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);

        } catch(Exception e){

            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        return chain.filter(exchange);
    }
}