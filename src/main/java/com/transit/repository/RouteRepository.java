package com.transit.repository;

import com.transit.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for Route.
 * All standard CRUD operations (findAll, findById, save, deleteById, existsById)
 * are auto-generated — no extra SQL needed.
 */
@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
    // Custom query example (used by the service for duplicate-destination guard):
    boolean existsByDestinationIgnoreCase(String destination);
}
