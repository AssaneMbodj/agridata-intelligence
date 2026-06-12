package com.agridata.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "alerte_sanitaire")
public class AlerteSanitaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exploitation_id", nullable = false)
    private Exploitation exploitation;

    @Column(name = "type_alerte", nullable = false, length = 50)
    private String typeAlerte;

    @Column(name = "niveau_gravite", nullable = false, length = 20)
    private String niveauGravite;

    @Column(name = "date_emission", nullable = false)
    private LocalDateTime dateEmission;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    public AlerteSanitaire() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Exploitation getExploitation() { return exploitation; }
    public void setExploitation(Exploitation exploitation) { this.exploitation = exploitation; }
    public String getTypeAlerte() { return typeAlerte; }
    public void setTypeAlerte(String typeAlerte) { this.typeAlerte = typeAlerte; }
    public String getNiveauGravite() { return niveauGravite; }
    public void setNiveauGravite(String niveauGravite) { this.niveauGravite = niveauGravite; }
    public LocalDateTime getDateEmission() { return dateEmission; }
    public void setDateEmission(LocalDateTime dateEmission) { this.dateEmission = dateEmission; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}