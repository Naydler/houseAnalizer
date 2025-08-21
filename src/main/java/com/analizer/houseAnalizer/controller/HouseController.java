package com.analizer.houseAnalizer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.analizer.houseAnalizer.entity.House;
import com.analizer.houseAnalizer.repository.HouseRepository;

@RestController
@RequestMapping("/house")
public class HouseController {

    private final HouseRepository repository;

    public HouseController(HouseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<House> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<House> getById(@PathVariable String id) {
        return repository.findById(id)
                .map(house -> ResponseEntity.ok(house))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public House create(@RequestBody House house) {
        return repository.save(house);
    }

}
