package com.javaweb.converter;

import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.javaweb.model.BuildingDTO;
import com.javaweb.repository.entity.BuildingEntity;

@Component 
public class BuildingDTOConverter {

    @Autowired 
    private ModelMapper modelMapper;

    public BuildingDTO convertToBuildingDTO(BuildingEntity item) {
        String areaRes = item.getRentAreas().stream()
                            .map(it -> it.getValue().toString())
                            .collect(Collectors.joining(","));

        BuildingDTO building = modelMapper.map(item, BuildingDTO.class);

        building.setAddress(item.getStreet() + ", " + item.getWard() + ", " + item.getDistrict().getName());
        building.setRentArea(areaRes);

        return building;
    }
}
