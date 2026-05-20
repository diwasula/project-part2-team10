package com.transit.exception;

/**
 * Thrown when a requested Route cannot be found.
 * The global handler maps this to HTTP 404.
 */
public class RouteNotFoundException extends RuntimeException {

    private final Long routeId;

    public RouteNotFoundException(Long id) {
        super("Route not found with id: " + id);
        this.routeId = id;
    }

    public Long getRouteId() { return routeId; }
}
