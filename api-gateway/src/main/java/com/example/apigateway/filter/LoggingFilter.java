package com.example.apigateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class LoggingFilter implements GlobalFilter, Ordered {

    public LoggingFilter() {
        System.out.println("========== LOGGING FILTER CREATED ==========");
    }

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {
        System.out.println("========== FILTER RUN ==========");

        String path = exchange.getRequest()
                .getURI()
                .getPath();

        System.out.println("========== Incoming request to: " + path + " ==========");

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
