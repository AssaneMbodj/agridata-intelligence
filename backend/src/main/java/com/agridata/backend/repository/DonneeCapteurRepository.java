package com.agridata.backend.repository;

import com.agridata.backend.entity.DonneeCapteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DonneeCapteurRepository extends JpaRepository<DonneeCapteur, Long> {
    
    // Extrait les 100 dernières métriques d'un animal spécifique pour tracer ses courbes de santé
    @Query("SELECT dc FROM DonneeCapteur dc WHERE dc.animal.id = :animalId ORDER BY dc.timestampCapture DESC")
    List<DonneeCapteur> findRecentMetricsByAnimal(@Param("animalId") Long animalId);
}