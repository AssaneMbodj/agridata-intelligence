package com.agridata.backend.controller;

import com.agridata.backend.dto.DonneeCapteurDTO;
import com.agridata.backend.service.ElevageAnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/iot")
@CrossOrigin(origins = "*")
public class IotController {

    private final ElevageAnalyticsService analyticsService;

    public IotController(ElevageAnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @PostMapping("/metrics")
    public ResponseEntity<DonneeCapteurDTO> receiveMetrics(@RequestBody DonneeCapteurDTO metricDTO) {
        return ResponseEntity.ok(analyticsService.saveSensorMetric(metricDTO));
    }

    @GetMapping("/metrics/animal/{id}")
    public ResponseEntity<List<DonneeCapteurDTO>> getAnimalMetricsHistory(@PathVariable Long id) {
        return ResponseEntity.ok(analyticsService.getHistory(id));
    }
}