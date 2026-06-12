package com.agridata.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DonneeCapteurDTO {
    private Long id;
    private Long animalId;
    private LocalDateTime timestampCapture;
    private BigDecimal temperatureCorporelle; // Converti en BigDecimal
    private Integer activiteMotrice;
    private Integer frequenceCardiaque;

    public DonneeCapteurDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAnimalId() { return animalId; }
    public void setAnimalId(Long animalId) { this.animalId = animalId; }
    public LocalDateTime getTimestampCapture() { return timestampCapture; }
    public void setTimestampCapture(LocalDateTime timestampCapture) { this.timestampCapture = timestampCapture; }
    
    // Getter et Setter corrigés en BigDecimal
    public BigDecimal getTemperatureCorporelle() { return temperatureCorporelle; }
    public void setTemperatureCorporelle(BigDecimal temperatureCorporelle) { this.temperatureCorporelle = temperatureCorporelle; }
    
    public Integer getActiviteMotrice() { return activiteMotrice; }
    public void setActiviteMotrice(Integer activiteMotrice) { this.activiteMotrice = activiteMotrice; }
    public Integer getFrequenceCardiaque() { return frequenceCardiaque; }
    public void setFrequenceCardiaque(Integer frequenceCardiaque) { this.frequenceCardiaque = frequenceCardiaque; }
}