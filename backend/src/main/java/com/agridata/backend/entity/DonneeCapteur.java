package com.agridata.backend.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "donnee_capteur")
public class DonneeCapteur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    @Column(name = "timestamp_capture", nullable = false)
    private LocalDateTime timestampCapture;

    @Column(name = "temperature_corporelle", nullable = false, precision = 4, scale = 2)
    private BigDecimal temperatureCorporelle;
    @Column(name = "activite_motrice", nullable = false)
    private Integer activiteMotrice;

    @Column(name = "frequence_cardiaque", nullable = false)
    private Integer frequenceCardiaque;

    public DonneeCapteur() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }
    public LocalDateTime getTimestampCapture() { return timestampCapture; }
    public void setTimestampCapture(LocalDateTime timestampCapture) { this.timestampCapture = timestampCapture; }
    public BigDecimal getTemperatureCorporelle() { return temperatureCorporelle; }
    public void setTemperatureCorporelle(BigDecimal temperatureCorporelle) { this.temperatureCorporelle = temperatureCorporelle; }
    public Integer getActiviteMotrice() { return activiteMotrice; }
    public void setActiviteMotrice(Integer activiteMotrice) { this.activiteMotrice = activiteMotrice; }
    public Integer getFrequenceCardiaque() { return frequenceCardiaque; }
    public void setFrequenceCardiaque(Integer frequenceCardiaque) { this.frequenceCardiaque = frequenceCardiaque; }
}