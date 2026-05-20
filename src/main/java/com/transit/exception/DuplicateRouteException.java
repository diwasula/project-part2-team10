package com.transit.exception;

/**
 * Thrown when a POST tries to create a route with a destination that already exists.
 * The global handler maps this to HTTP 409 Conflict.
 */
public class DuplicateRouteException extends RuntimeException {

    public DuplicateRouteException(String destination) {
        super("A route to '" + destination + "' already exists");
    }
}
