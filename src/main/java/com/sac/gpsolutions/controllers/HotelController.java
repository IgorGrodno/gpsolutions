package com.sac.gpsolutions.controllers;

import com.sac.gpsolutions.models.DTOs.HotelCreateDTO;
import com.sac.gpsolutions.models.DTOs.HotelDTOShortDescription;
import com.sac.gpsolutions.models.entities.Hotel;
import com.sac.gpsolutions.services.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService service;

    @GetMapping("/hotels")
    public List<HotelDTOShortDescription> getAll() {
        return service.getAll();
    }

    @GetMapping("/hotels/{id}")
    public Hotel getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping("/hotels")
    public HotelDTOShortDescription create(@RequestBody HotelCreateDTO hotel) {
        return service.create(hotel);
    }

    @GetMapping("/search")
    public List<HotelDTOShortDescription> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String amenities
    ) {
        return service.search(name, brand, city, country, amenities);
    }

    @PostMapping("/hotels/{id}/amenities")
    public void addAmenities(@PathVariable Long id, @RequestBody List<String> amenities) {
        service.addAmenities(id, amenities);
    }

    @GetMapping("/histogram/{param}")
    public Map<String, Long> histogram(@PathVariable String param) {
        return service.histogram(param);
    }
}
