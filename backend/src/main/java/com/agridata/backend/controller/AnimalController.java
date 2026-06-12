package com.agridata.backend.controller;

import com.agridata.backend.dto.AnimalDTO;
import com.agridata.backend.service.AnimalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exploitations") // Route unique dédiée à la ressource Animal
@CrossOrigin(origins = "*")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    // Permet d'ajouter un animal directement via la ressource globale /api/animals
    @PostMapping
    public ResponseEntity<AnimalDTO> createAnimal(@RequestBody AnimalDTO animalDTO) {
        return ResponseEntity.ok(animalService.registerAnimal(animalDTO));
    }
}