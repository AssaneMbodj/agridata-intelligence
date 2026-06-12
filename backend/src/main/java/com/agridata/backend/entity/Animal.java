package com.agridata.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "animal")
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rfid_tag", nullable = false, unique = true, length = 15)
    private String rfidTag;

    @Column(name = "numero_national", nullable = false, unique = true, length = 10)
    private String numeroNational;

    @Column(nullable = false, length = 50)
    private String espece;

    @Column(nullable = false, length = 50)
    private String race;

    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;
    @Column(name = "statut_sante", nullable = false, length = 30)
    private String statutSante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exploitation_id")
    private Exploitation exploitation;

    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DonneeCapteur> donneesCapteurs;

    public Animal() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRfidTag() { return rfidTag; }
    public void setRfidTag(String rfidTag) { this.rfidTag = rfidTag; }
    public String getNumeroNational() { return numeroNational; }
    public void setNumeroNational(String numeroNational) { this.numeroNational = numeroNational; }
    public String getEspece() { return espece; }
    public void setEspece(String species) { this.espece = species; }
    public String getRace() { return race; }
    public void setRace(String race) { this.race = race; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
    public String getStatutSante() { return statutSante; }
    public void setStatutSante(String statutSante) { this.statutSante = statutSante; }
    public Exploitation getExploitation() { return exploitation; }
    public void setExploitation(Exploitation exploitation) { this.exploitation = exploitation; }
    public List<DonneeCapteur> getDonneesCapteurs() { return donneesCapteurs; }
    public void setDonneesCapteurs(List<DonneeCapteur> donneesCapteurs) { this.donneesCapteurs = donneesCapteurs; }
}