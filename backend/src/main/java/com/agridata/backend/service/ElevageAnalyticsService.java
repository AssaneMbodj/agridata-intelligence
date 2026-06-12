package com.agridata.backend.service;

import com.agridata.backend.dto.DonneeCapteurDTO;
import com.agridata.backend.entity.Animal;
import com.agridata.backend.entity.DonneeCapteur;
import com.agridata.backend.repository.AnimalRepository;
import com.agridata.backend.repository.DonneeCapteurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ElevageAnalyticsService {

    private final DonneeCapteurRepository capteurRepository;
    private final AnimalRepository animalRepository;

    public ElevageAnalyticsService(DonneeCapteurRepository capteurRepository, AnimalRepository animalRepository) {
        this.capteurRepository = capteurRepository;
        this.animalRepository = animalRepository;
    }

    @Transactional
    public DonneeCapteurDTO saveSensorMetric(DonneeCapteurDTO dto) {
        Animal animal = animalRepository.findById(dto.getAnimalId())
                .orElseThrow(() -> new RuntimeException("Animal non identifie"));

        DonneeCapteur metric = new DonneeCapteur();
        metric.setAnimal(animal);
        metric.setTimestampCapture(dto.getTimestampCapture());
        metric.setTemperatureCorporelle(dto.getTemperatureCorporelle());
        metric.setActiviteMotrice(dto.getActiviteMotrice());
        metric.setFrequenceCardiaque(dto.getFrequenceCardiaque());

        // Algorithme metier avec compareTo() : si temperature > 39.8
        if (metric.getTemperatureCorporelle() != null && 
            metric.getTemperatureCorporelle().compareTo(new BigDecimal("39.8")) > 0 || 
            metric.getFrequenceCardiaque() > 95) {
            animal.setStatutSante("ALERTE_SUREXCITATION");
            animalRepository.save(animal);
        }

        DonneeCapteur saved = capteurRepository.save(metric);
        dto.setId(saved.getId());
        return dto;
    }

    @Transactional(readOnly = true)
    public List<DonneeCapteurDTO> getHistory(Long animalId) {
        return capteurRepository.findRecentMetricsByAnimal(animalId)
                .stream()
                .map(m -> {
                    DonneeCapteurDTO d = new DonneeCapteurDTO();
                    d.setId(m.getId());
                    d.setAnimalId(m.getAnimal().getId());
                    d.setTimestampCapture(m.getTimestampCapture());
                    d.setTemperatureCorporelle(m.getTemperatureCorporelle());
                    d.setActiviteMotrice(m.getActiviteMotrice());
                    d.setFrequenceCardiaque(m.getFrequenceCardiaque());
                    return d;
                }).collect(Collectors.toList());
    }
}