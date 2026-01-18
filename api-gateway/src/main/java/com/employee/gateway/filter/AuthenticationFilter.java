package com.employee.gateway.filter;

import com.employee.gateway.util.JwtUtil;
import lombok.extern.apachecommons.CommonsLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@CommonsLog
@Slf4j
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    @Autowired
    private JwtUtil jwtUtil;

    public AuthenticationFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {

        return (exchange, chain) -> {

            ServerHttpRequest request = exchange.getRequest();

            log.info("Processing request : {} {}",
                    request.getMethod(),
                    request.getURI()
            );

            if(!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION)){

                log.error("Missing authorization header");

                return onError(exchange, "Missing authorization header", HttpStatus.UNAUTHORIZED);
            }

            String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

            if(authHeader == null || !authHeader.startsWith("Bearer ")) {

                log.error("Invalid authorization header format");

                return onError(exchange,
                        "Invalid authorization header",
                        HttpStatus.UNAUTHORIZED);
            }

            String token = authHeader.substring(7);

            try {

                if(!jwtUtil.isTokenValid(token)) {
                    log.error("Invalid Jwt token");
                    return onError(exchange, "Invalid Jwt token", HttpStatus.UNAUTHORIZED);
                }

                //add username to request header for downstream service
                String userName = jwtUtil.extractUsername(token);
                log.info("valid token for user {}:" + userName);

                ServerHttpRequest modifiedRequest = exchange.getRequest()
                        .mutate()
                        .header("X-User-Name", userName)
                        .build();

                return chain.filter(
                        exchange
                                .mutate()
                                .request(modifiedRequest)
                                .build()
                );

            } catch (Exception e) {

                log.error("JWT validation error: {}", e.getMessage());

                return onError(exchange,
                        "JWT validation failed",
                        HttpStatus.UNAUTHORIZED);
            }

        };
    }


    private Mono<Void> onError(ServerWebExchange exchange,
                               String message,
                               HttpStatus status){
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        return response.setComplete();
    }

    public static class Config {
        //Configuration properties if needed
    }
}
