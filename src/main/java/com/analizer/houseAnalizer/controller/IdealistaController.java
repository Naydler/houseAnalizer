package com.analizer.houseAnalizer.controller;
import com.analizer.houseAnalizer.entity.House;
import com.analizer.houseAnalizer.service.IdealistaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/idealista")
public class IdealistaController {

    private final IdealistaService idealistaService;

    public IdealistaController(IdealistaService idealistaService) {
        this.idealistaService = idealistaService;
    }

    @GetMapping("/search")
    public List<House> searchHouses(
            @RequestParam String center, // format: "lat,long" (ej. "40.4168,-3.7038")
            @RequestParam String propertyType, // types: "flat", "house", "newHome", "garage", "office", "premise"
            @RequestParam int distance) { // distance in meters
        return idealistaService.searchHouses(center, propertyType, distance);
    }
}