package com.agridata.backend.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class AnimalDTO {
    private Long id;
    private String rfidTag;
    private String numeroNational;
    private String espece;
    private String race;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateNaissance;
    private String statutSante;
    private Long exploitationId;

    public AnimalDTO() {}

    // Getters, Setters et Constructeur d'assemblage
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRfidTag() { return rfidTag; }
    public void setRfidTag(String rfidTag) { this.rfidTag = rfidTag; }
    public String getNumeroNational() { return numeroNational; }
    public void setNumeroNational(String numeroNational) { this.numeroNational = numeroNational; }
    public String getEspece() { return espece; }
    public void setEspece(String espece) { this.espece = espece; }
    public String getRace() { return race; }
    public void setRace(String race) { this.race = race; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
    public String getStatutSante() { return statutSante; }
    public void setStatutSante(String statutSante) { this.statutSante = statutSante; }
    public Long getExploitationId() { return exploitationId; }
    public void setExploitationId(Long exploitationId) { this.exploitationId = exploitationId; }
}