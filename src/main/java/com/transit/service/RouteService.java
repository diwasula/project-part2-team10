package com.transit.service;

import com.transit.exception.DuplicateRouteException;
import com.transit.exception.RouteNotFoundException;
import com.transit.model.Route;
import com.transit.repository.RouteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * RouteService — owns all business logic for Route management.
 *
 * Responsibilities:
 *  - Delegate persistence to RouteRepository
 *  - Enforce business rules (duplicate-destination guard, etc.)
 *  - Throw domain exceptions that the GlobalExceptionHandler converts to HTTP responses
 *
 * The controller stays thin: it only handles HTTP concerns (parsing, status codes).
 */
@Service
@Transactional(readOnly = true)   // default to read-only; write methods override
public class RouteService {

    private final RouteRepository repo;

    // Constructor injection — preferred over @Autowired field injection
    public RouteService(RouteRepository repo) {
        this.repo = repo;
    }

    /**
     * Returns every route ordered by id ascending.
     */
    public List<Route> findAll() {
        return repo.findAll();
    }

    /**
     * Finds a single route or throws RouteNotFoundException (→ 404).
     */
    public Route findById(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RouteNotFoundException(id));
    }

    /**
     * Persists a new route.
     * Rejects duplicates to keep route names unique across the transit network.
     */
    @Transactional
    public Route create(Route route) {
        if (repo.existsByDestinationIgnoreCase(route.getDestination())) {
            throw new DuplicateRouteException(route.getDestination());
        }
        return repo.save(route);
    }

    /**
     * Removes a route by id, returning 204 to the caller.
     * Throws RouteNotFoundException if the id is unknown (→ 404).
     */
    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RouteNotFoundException(id);
        }
        repo.deleteById(id);
    }

    /**
     * Convenience: average distance across all routes.
     * Mirrors the getAverageRouteDistance() logic from Part 1's TransitHub.
     */
    public double getAverageDistance() {
        List<Route> routes = repo.findAll();
        if (routes.isEmpty()) return 0.0;
        return routes.stream()
                     .mapToInt(Route::getDistance)
                     .average()
                     .orElse(0.0);
    }
}
