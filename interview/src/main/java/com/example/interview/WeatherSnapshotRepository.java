package com.example.interview;



import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WeatherSnapshotRepository extends JpaRepository<WeatherSnapshot, Long> {
    List<WeatherSnapshot> findByLocationId(Long locationId);
}
