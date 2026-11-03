package com.javaweb.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.javaweb.model.BuildingDTO;
import com.javaweb.repository.DistrictRepository;
import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.DistrictEntity;
import com.javaweb.repository.entity.RentAreaEntity;

@Component 
public class BuildingDTOConverter {
    @Autowired 
    private DistrictRepository districtRepository;

    @Autowired 
    private RentAreaRepository rentAreaRepository;

    @Autowired 
    private ModelMapper modelMapper;

    public BuildingDTO convertToBuildingDTO(BuildingEntity item) {
        DistrictEntity district = districtRepository.findNameById(item.getDistrictId());

        List<RentAreaEntity> rentAreas = rentAreaRepository.getValueByBuildingId(item.getId());
        String areaRes = rentAreas.stream()
                            .map(it -> it.getValue().toString())
                            .collect(Collectors.joining(","));

        BuildingDTO building = modelMapper.map(item, BuildingDTO.class);

        building.setAddress(item.getStreet() + ", " + item.getWard() + ", " + district.getName());
        building.setRentArea(areaRes);

        return building;
    }
}
