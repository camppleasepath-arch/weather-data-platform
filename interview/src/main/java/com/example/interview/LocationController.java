package com.example.interview;



import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/locations")
public class LocationController {
	private final WeatherSnapshotRepository snapshotRepository;
    private final LocationRepository locationRepository;
    private final WeatherService weatherService;
    public LocationController(LocationRepository locationRepository,
            WeatherService weatherService,
            WeatherSnapshotRepository snapshotRepository) {
this.locationRepository = locationRepository;
this.weatherService = weatherService;
this.snapshotRepository = snapshotRepository;
}
    

    @PostMapping
    public Location addLocation(@RequestBody Location location) {
        return locationRepository.save(location);
    }

    @GetMapping
    public List<Location> getAll() {
        return locationRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        locationRepository.deleteById(id);
    }

    @GetMapping("/{id}/refresh")
  /*  public String refresh(@PathVariable Long id) {
        Location loc = locationRepository.findById(id).orElseThrow();
        loc.setLastSyncedAt(LocalDateTime.now());
        locationRepository.save(loc);
        return weatherService.fetchWeather(loc.getName());
    }*/
    @GetMapping("/{id}/history")
    public List<WeatherSnapshot> history(@PathVariable Long id) {
        return snapshotRepository.findByLocationId(id);
    }@PutMapping("/{id}")
    public Location update(@PathVariable Long id, @RequestBody Location updated) {
        Location loc = locationRepository.findById(id).orElseThrow();

        loc.setFavorite(updated.getFavorite());
        return locationRepository.save(loc);
    }
    @GetMapping("/{id}/forecast")
    public String forecast(@PathVariable Long id) {
        Location loc = locationRepository.findById(id).orElseThrow();
        return weatherService.fetchForecast(loc.getName());
    }
    
    
    
    @GetMapping("/{id}/refresh")
    public WeatherSnapshot refresh(@PathVariable Long id) {

        Location loc = locationRepository.findById(id).orElseThrow();

        var json = weatherService.fetchWeatherData(loc.getName());

        double temp = json.getJSONObject("main").getDouble("temp");
        int humidity = json.getJSONObject("main").getInt("humidity");
        String description = json.getJSONArray("weather")
                                  .getJSONObject(0)
                                  .getString("description");

        WeatherSnapshot snapshot = new WeatherSnapshot();
        snapshot.setTemperature(temp);
        snapshot.setHumidity(humidity);
        snapshot.setDescription(description);
        snapshot.setRecordedAt(java.time.LocalDateTime.now());
        snapshot.setLocation(loc);

        snapshotRepository.save(snapshot);

        loc.setLastSyncedAt(java.time.LocalDateTime.now());
        locationRepository.save(loc);

        return snapshot;
    }
}




