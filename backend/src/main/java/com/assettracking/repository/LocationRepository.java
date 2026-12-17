package com.assettracking.repository;

import com.assettracking.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;


public interface LocationRepository extends JpaRepository<Location,Long> {
    boolean existsByLocationNameIgnoreCase(String locationName);
    boolean existsByLocationNameIgnoreCaseAndIdNot(String locationName,Long id);
    Optional<Location> findByLocationNameIgnoreCase(String LocationName);
    Optional<Location> findByLocationCodeIgnoreCase(String LocationCode);
    List<Location> findByLocationNameContainingIgnoreCase(String name);
    List<Location> findByLocationCodeContainingIgnoreCase(String code);


}
