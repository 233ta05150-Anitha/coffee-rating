package com.anitha.coffee_rating;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
@CrossOrigin(origins = "*")
public class CoffeeController {

    private final CoffeeRepository coffeeRepository;

    public CoffeeController(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    // Get all coffees
    @GetMapping
    public List<Coffee> getAllCoffees() {
        return coffeeRepository.findAll();
    }

    // Vote for a coffee
    @PostMapping("/{id}/vote")
    public ResponseEntity<?> voteForCoffee(@PathVariable int id) {

        boolean updated = coffeeRepository.vote(id);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(coffeeRepository.findAll());
    }
}