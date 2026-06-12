package com.agridata.backend.repository;

import com.agridata.backend.entity.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    Optional<Animal> findByRfidTag(String rfidTag);
    List<Animal> findByExploitationId(Long exploitationId);

    // Requête analytique personnalisée : Trouve les animaux en anomalie thermique selon l'espèce
    @Query("SELECT a FROM Animal a JOIN a.donneesCapteurs dc WHERE " +
           "(a.espece = 'Bovin' AND dc.temperatureCorporelle > 39.5) OR " +
           "(a.espece = 'Ovin' AND dc.temperatureCorporelle > 40.0) " +
           "ORDER BY dc.timestampCapture DESC")
    List<Animal> findAnimalsInHyperthermia();
}