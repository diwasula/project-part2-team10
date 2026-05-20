package com.transit.controller;

import com.transit.model.Route;
import com.transit.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * TransitHubController — serves the Thymeleaf HTML pages.
 *
 * Separate from the REST controller so that:
 *  - REST API (/api/transit) stays pure JSON for AJAX / curl / Postman
 *  - HTML pages (/transit) use server-side rendering via Thymeleaf
 *
 * Routes:
 *  GET  /transit          → transit-hub.html  (list + form)
 *  POST /transit          → validate, save, redirect
 *  GET  /transit/{id}/delete → delete and redirect
 */
@Controller
@RequestMapping("/transit")
public class TransitHubController {

    private final RouteService routeService;

    public TransitHubController(RouteService routeService) {
        this.routeService = routeService;
    }

    /**
     * Display all routes and expose an empty Route for the creation form.
     */
    @GetMapping
    public String listRoutes(Model model) {
        model.addAttribute("routes",      routeService.findAll());
        model.addAttribute("route",       new Route());           // bound to the form
        model.addAttribute("avgDistance", routeService.getAverageDistance());
        return "transit-hub";
    }

    /**
     * Handle the HTML form POST.
     * On validation error → re-render the page with inline error messages.
     * On success → PRG (Post-Redirect-Get) pattern to prevent duplicate submission.
     */
    @PostMapping
    public String createRoute(@Valid @ModelAttribute("route") Route route,
                              BindingResult result,
                              Model model,
                              RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("routes",      routeService.findAll());
            model.addAttribute("avgDistance", routeService.getAverageDistance());
            return "transit-hub";   // re-render with errors
        }

        try {
            routeService.create(route);
            flash.addFlashAttribute("successMessage",
                "Route to '" + route.getDestination() + "' created successfully!");
        } catch (Exception ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/transit";
    }

    /**
     * Simple GET-based delete (safe for HTML links without JavaScript).
     */
    @GetMapping("/{id}/delete")
    public String deleteRoute(@PathVariable Long id, RedirectAttributes flash) {
        try {
            routeService.delete(id);
            flash.addFlashAttribute("successMessage", "Route deleted.");
        } catch (Exception ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/transit";
    }
}
