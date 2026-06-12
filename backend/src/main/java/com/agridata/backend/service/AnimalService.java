package com.agridata.backend.service;

import com.agridata.backend.dto.AnimalDTO;
import com.agridata.backend.entity.Animal;
import com.agridata.backend.entity.Exploitation;
import com.agridata.backend.entity.ResourceNotFoundException;
import com.agridata.backend.repository.AnimalRepository;
import com.agridata.backend.repository.ExploitationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;
    private final ExploitationRepository exploitationRepository;

    public AnimalService(AnimalRepository animalRepository, ExploitationRepository exploitationRepository) {
        this.animalRepository = animalRepository;
        this.exploitationRepository = exploitationRepository;
    }

    @Transactional(readOnly = true)
    public List<AnimalDTO> getAnimalsByExploitation(Long exploitationId) {
        return animalRepository.findByExploitationId(exploitationId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public AnimalDTO registerAnimal(AnimalDTO dto) {
        Animal animal = new Animal();
        animal.setRfidTag(dto.getRfidTag());
        animal.setNumeroNational(dto.getNumeroNational());
        animal.setEspece(dto.getEspece());
        animal.setRace(dto.getRace());
        animal.setDateNaissance(dto.getDateNaissance());
        animal.setStatutSante(dto.getStatutSante());

        if (dto.getExploitationId() != null) {
        	Exploitation exp = exploitationRepository.findById(dto.getExploitationId())
        	        .orElseThrow(() -> new ResourceNotFoundException("Exploitation introuvable avec l'ID : " + dto.getExploitationId()));
            animal.setExploitation(exp);
        }

        Animal savedAnimal = animalRepository.save(animal);
        return convertToDTO(savedAnimal);
    }

    private AnimalDTO convertToDTO(Animal animal) {
        AnimalDTO dto = new AnimalDTO();
        dto.setId(animal.getId());
        dto.setRfidTag(animal.getRfidTag());
        dto.setNumeroNational(animal.getNumeroNational());
        dto.setEspece(animal.getEspece());
        dto.setRace(animal.getRace());
        dto.setDateNaissance(animal.getDateNaissance());
        dto.setStatutSante(animal.getStatutSante());
        if (animal.getExploitation() != null) {
            dto.setExploitationId(animal.getExploitation().getId());
        }
        return dto;
    }
}