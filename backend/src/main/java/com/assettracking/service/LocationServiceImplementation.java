package com.assettracking.service;

import com.assettracking.entity.Location;
import com.assettracking.repository.LocationRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationServiceImplementation implements LocationService{

    private final LocationRepository locationRepository;
    private final ModelMapper modelMapper;

}
