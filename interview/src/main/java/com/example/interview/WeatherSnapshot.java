package com.example.interview;



import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class WeatherSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double temperature;
    private Integer humidity;
    private String description;
    private LocalDateTime recordedAt;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public WeatherSnapshot() {}

    public Long getId() { return id; }

    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }

    public Integer getHumidity() { return humidity; }
    public void setHumidity(Integer humidity) { this.humidity = humidity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}






