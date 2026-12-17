package com.assettracking.service;

import com.assettracking.dto.LocationDTO.LocationRequestDTO;
import com.assettracking.dto.LocationDTO.LocationResponseDTO;
import com.assettracking.entity.Location;

import java.util.List;

public interface LocationService {
    public List<LocationResponseDTO> getAllLocations();
    public LocationResponseDTO createLocation(LocationRequestDTO locationRequestDTO);
    public LocationResponseDTO getLocationByName(String locationName);
    public LocationResponseDTO getLocationByCode(String locationCode);
    public LocationResponseDTO updateLocation(Long id,LocationRequestDTO locationRequestDTO);
    public List<LocationResponseDTO> searchLocation( String locationName);
    public List<LocationResponseDTO> searchLocationCode(String locationCode);
}
