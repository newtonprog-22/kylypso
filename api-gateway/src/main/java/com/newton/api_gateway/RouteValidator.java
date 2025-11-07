package com.newton.api_gateway;

import org.springframework.http.HttpMethod;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Predicate;

@Component
public class RouteValidator {

    private final List<UrlRule> openApiEndpoints = List.of(
            new UrlRule("/api/v1/user/", HttpMethod.POST),
            new UrlRule("/api/v1/user/find-by-username/")
    );

    public Predicate<ServerHttpRequest> notInExcluded = request ->
            openApiEndpoints
                    .stream()
                    .noneMatch(rule -> matchesRule(request, rule));

    private boolean matchesRule(ServerHttpRequest request, UrlRule rule) {
        boolean pathMatches = request.getURI().getPath().startsWith(rule.path());
        boolean methodMatches = request.getMethod() == rule.method();
        return pathMatches && methodMatches;
    }

    private record UrlRule(String path, HttpMethod method) {
        UrlRule(String path) {
            this(path, HttpMethod.GET);
        }
    }

}
