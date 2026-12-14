package com.assettracking.service;

import com.assettracking.dto.LocationDTO.LocationRequestDTO;
import com.assettracking.dto.LocationDTO.LocationResponseDTO;
import com.assettracking.entity.Location;
import com.assettracking.repository.LocationRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationServiceImplementation implements LocationService{

    private final LocationRepository locationRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<LocationResponseDTO> getAllLocations() {
        return List.of();
    }

    @Override
    public LocationResponseDTO createLocation(LocationRequestDTO locationRequestDTO) {
        return null;
    }

    @Override
    public LocationResponseDTO getLocationByName(String locationName) {
        return null;
    }

    @Override
    public LocationResponseDTO getLocationByCode(String locationCode) {
        return null;
    }

    @Override
    public LocationResponseDTO updateLocation(LocationRequestDTO locationRequestDTO) {
        return null;
    }
}
