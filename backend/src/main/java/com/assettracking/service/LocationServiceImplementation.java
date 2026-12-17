package com.assettracking.service;

import com.assettracking.dto.LocationDTO.LocationRequestDTO;
import com.assettracking.dto.LocationDTO.LocationResponseDTO;
import com.assettracking.entity.Location;
import com.assettracking.exception.DuplicateResourceFoundException;
import com.assettracking.exception.ResourceNotFoundException;
import com.assettracking.repository.LocationRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationServiceImplementation implements LocationService{

    private final LocationRepository locationRepository;

    @Override
    public List<LocationResponseDTO> searchLocation(String locationName) {
        List<Location> locationList=locationRepository.findByLocationNameContainingIgnoreCase(locationName);
        return locationList.stream().
                map(
                location -> modelMapper.
                        map(location,LocationResponseDTO.class
                        ))
                .toList();
    }

    @Override
    public List<LocationResponseDTO> searchLocationCode(String locationCode) {
        List<Location> locationList=locationRepository.findByLocationCodeContainingIgnoreCase(locationCode);

        return locationList.stream().
                map(
                        location -> modelMapper.
                                map(location,LocationResponseDTO.class)).
                toList();
    }

    private final ModelMapper modelMapper;

    @Override
    public List<LocationResponseDTO> getAllLocations() {
        List<Location> locationList=locationRepository.findAll();

        return locationList.stream().map(location->modelMapper.map(location,LocationResponseDTO.class)).toList();
    }

    @Override
    public LocationResponseDTO createLocation(LocationRequestDTO locationRequestDTO) {
         if(locationRepository.existsByLocationNameIgnoreCase(locationRequestDTO.getLocationName()))
             throw new DuplicateResourceFoundException("Location name is already found: "+locationRequestDTO.getLocationName());

         Location location=modelMapper.map(locationRequestDTO,Location.class);
         Location saveLocation=locationRepository.save(location);

        return modelMapper.map(saveLocation,LocationResponseDTO.class);
    }

    @Override
    public LocationResponseDTO getLocationByName(String locationName) {
        Location location=locationRepository.findByLocationNameIgnoreCase(locationName).orElseThrow(
                () -> new ResourceNotFoundException("Location is not  Exists by this name: "+locationName));

        return modelMapper.map(location,LocationResponseDTO.class);
    }

    @Override
    public LocationResponseDTO getLocationByCode(String locationCode) {
        Location location=locationRepository.findByLocationCodeIgnoreCase(locationCode).orElseThrow(
                ()->new ResourceNotFoundException("Location is not Exists by this Location Code: "+locationCode));

        return modelMapper.map(location,LocationResponseDTO.class);
    }

    @Transactional
    @Override
    public LocationResponseDTO updateLocation(Long id,LocationRequestDTO locationRequestDTO) {
        Location location=locationRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Location is not found for this id: "+id));
        if(locationRepository.existsByLocationNameIgnoreCaseAndIdNot(locationRequestDTO.getLocationName(),id))
            throw  new DuplicateResourceFoundException("Location is already exists");

        location.setLocationName(locationRequestDTO.getLocationName());
        location.setLocationCode(locationRequestDTO.getLocationCode());


        return modelMapper.map(location,LocationResponseDTO.class);
    }
}
