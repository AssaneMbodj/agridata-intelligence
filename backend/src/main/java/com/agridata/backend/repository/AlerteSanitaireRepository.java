package com.agridata.backend.repository;

import com.agridata.backend.entity.AlerteSanitaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlerteSanitaireRepository extends JpaRepository<AlerteSanitaire, Long> {
    List<AlerteSanitaire> findByExploitationIdOrderByDateEmissionDesc(Long exploitationId);
}