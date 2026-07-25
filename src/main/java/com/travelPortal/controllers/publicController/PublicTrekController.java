package com.travelPortal.controllers.publicController;

import com.travelPortal.entities.Trek;
import com.travelPortal.services.service.TrekService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/treks")
@RequiredArgsConstructor
public class PublicTrekController {

    private final TrekService service;

    @GetMapping
    public List<Trek> getAll() {
        return service.getAll();
    }

    @GetMapping("/{slug}")
    public Trek detail(@PathVariable String slug) {
        return service.getBySlug(slug);
    }

    @GetMapping("/destination/{destinationId}")
    public List<Trek> getByDestination(@PathVariable String destinationId) {
        return service.getByDestination(destinationId);
    }

    @GetMapping("/region/{region}")
    public List<Trek> getByRegion(@PathVariable String region) {
        return service.getByRegion(region);
    }

    @GetMapping("/difficulty/{difficulty}")
    public List<Trek> getByDifficulty(@PathVariable String difficulty) {
        return service.getByDifficulty(difficulty);
    }
}