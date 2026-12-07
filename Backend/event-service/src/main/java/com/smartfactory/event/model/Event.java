package com.smartfactory.event.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Une mesure envoyee par une machine (temperature, vibration, ...).
 * Chaque instance correspond a une ligne de la table "events".
 */
@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Identifiant de la machine (elle vit dans machine-service, pas ici)
    @Column(nullable = false)
    private Long machineId;

    // Type de mesure : TEMPERATURE, VIBRATION, PRESSION...
    @Column(nullable = false, length = 50)
    private String type;

    @Column(nullable = false)
    private Double value;

    @Column(length = 20)
    private String unit;

    // Moment ou la mesure a ete prise
    @Column(nullable = false)
    private LocalDateTime measuredAt;

    public Event() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getMachineId() { return machineId; }
    public void setMachineId(Long machineId) { this.machineId = machineId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public LocalDateTime getMeasuredAt() { return measuredAt; }
    public void setMeasuredAt(LocalDateTime measuredAt) { this.measuredAt = measuredAt; }
}