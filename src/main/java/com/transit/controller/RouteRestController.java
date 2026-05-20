package com.transit.controller;

import com.transit.model.Route;
import com.transit.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * RouteRestController — REST API for the Route entity.
 *
 * Base path : /api/transit
 *
 * Endpoints:
 *  GET    /api/transit          → 200 list of all routes
 *  GET    /api/transit/{id}     → 200 single route  |  404 if not found
 *  POST   /api/transit          → 201 new route      |  400 on validation error | 409 on duplicate
 *  DELETE /api/transit/{id}     → 204 no content     |  404 if not found
 *  GET    /api/transit/stats    → 200 aggregate stats (avg distance, total routes)
 *
 * The controller is intentionally thin:
 *  - Input validation is delegated to @Valid + GlobalExceptionHandler
 *  - Business logic lives in RouteService
 *  - Error responses are produced by GlobalExceptionHandler (no try/catch here)
 */
@RestController
@RequestMapping("/api/transit")
@CrossOrigin(origins = "*")   // allow the Thymeleaf/static front-end to call this API freely
public class RouteRestController {

    private final RouteService routeService;

    public RouteRestController(RouteService routeService) {
        this.routeService = routeService;
    }

    // ── GET /api/transit ─────────────────────────────────────────────────────
    /**
     * Retrieve a collection of all routes.
     * Returns an empty array (not 404) when no routes exist.
     */
    @GetMapping
    public ResponseEntity<List<Route>> getAllRoutes() {
        return ResponseEntity.ok(routeService.findAll());
    }

    // ── GET /api/transit/{id} ────────────────────────────────────────────────
    /**
     * Retrieve a specific route by ID.
     * GlobalExceptionHandler converts RouteNotFoundException → 404 JSON body.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Route> getRouteById(@PathVariable Long id) {
        return ResponseEntity.ok(routeService.findById(id));
    }

    // ── POST /api/transit ────────────────────────────────────────────────────
    /**
     * Create a new route.
     *
     * @Valid triggers Jakarta Bean Validation on the request body.
     * Any constraint violation is caught by GlobalExceptionHandler → 400 with fieldErrors map.
     * Duplicate destination → 409 (via DuplicateRouteException in service).
     */
    @PostMapping
    public ResponseEntity<Route> createRoute(@Valid @RequestBody Route route) {
        Route saved = routeService.create(route);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ── DELETE /api/transit/{id} ─────────────────────────────────────────────
    /**
     * Delete a route and return 204 No Content.
     * GlobalExceptionHandler converts RouteNotFoundException → 404.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoute(@PathVariable Long id) {
        routeService.delete(id);
        return ResponseEntity.noContent().build();   // 204
    }

    // ── GET /api/transit/stats ───────────────────────────────────────────────
    /**
     * Aggregate statistics — mirrors TransitHub.getAverageRouteDistance() from Part 1.
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        List<Route> routes = routeService.findAll();
        Map<String, Object> stats = Map.of(
            "totalRoutes",       routes.size(),
            "averageDistanceKm", routeService.getAverageDistance()
        );
        return ResponseEntity.ok(stats);
    }
}
