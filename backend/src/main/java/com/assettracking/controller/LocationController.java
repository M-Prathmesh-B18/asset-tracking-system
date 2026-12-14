package com.assettracking.controller;

import com.assettracking.dto.LocationDTO.LocationRequestDTO;
import com.assettracking.dto.LocationDTO.LocationResponseDTO;
import com.assettracking.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LocationController {

    private LocationService locationService;

    @GetMapping("/locations")
    public ResponseEntity<List<LocationResponseDTO>> getAllLocations(){
        return ResponseEntity.ok().body(locationService.getAllLocations());
    }

    @PostMapping("/locations")
    public ResponseEntity<LocationResponseDTO> createLocation(@RequestBody LocationRequestDTO locationRequestDTO){
        return ResponseEntity.ok().body(locationService.createLocation(locationRequestDTO));
    }

    @GetMapping("/locations/{locationName}")
    public ResponseEntity<LocationResponseDTO> getLocationByName(@PathVariable String name){
        return ResponseEntity.ok().body(locationService.getLocationByName(name));
    }

    @GetMapping("/locations/{locationCode}")
    public ResponseEntity<LocationResponseDTO> getLocationByCode(@PathVariable String code){
        return ResponseEntity.ok().body(locationService.getLocationByCode(code));
    }

    @PostMapping("/locations")
    public ResponseEntity<LocationResponseDTO> updateLocation(@RequestBody LocationRequestDTO locationRequestDTO){
        return ResponseEntity.ok().body(locationService.updateLocation(locationRequestDTO));
    }

}
