package com.javaweb.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javaweb.model.BuildingDTO;
import com.javaweb.model.BuildingRequestDTO;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.DistrictEntity;
import com.javaweb.service.BuildingService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;;

@RestController
public class BuildingAPI {
    @PersistenceContext 
    private EntityManager entityManager;

    @Autowired 
    private BuildingService buildingService;

    @Autowired 
    private BuildingRepository buildingRepository;

    @GetMapping(value="/api/building/")
    public List<BuildingDTO> getBuilding(@RequestParam Map<String, Object> params,
                                        @RequestParam (name="typeCode", required = false) List<String> typeCode) {
        return buildingService.findAll(params, typeCode);
    }

    @GetMapping(value="/api/building/{id}")
    public BuildingDTO getBuildingById(@PathVariable Long id) {
        BuildingDTO result = new BuildingDTO();

        // BuildingEntity buildingEntity = buildingRepository.findById(id).orElseThrow(() -> new RuntimeException("Building not found"));

        return result;
    }

    @PostMapping(value="/api/building/")
    @Transactional 
    public void createBuilding(@RequestBody BuildingRequestDTO buildingRequestDTO) {
        BuildingEntity buildingEntity = new BuildingEntity();

        buildingEntity.setName(buildingRequestDTO.getName());
        buildingEntity.setStreet(buildingRequestDTO.getStreet());
        buildingEntity.setWard(buildingRequestDTO.getWard());
        buildingEntity.setManagerName(buildingRequestDTO.getManagerName());
        buildingEntity.setManagerPhoneNumber(buildingRequestDTO.getManagerPhoneNumber());
        buildingEntity.setNumberOfBasement(buildingRequestDTO.getNumberOfBasement());
        buildingEntity.setRentPrice(buildingRequestDTO.getRentPrice());

        DistrictEntity districtEntity = new DistrictEntity();
        districtEntity.setId(buildingRequestDTO.getDistrictId());

        buildingEntity.setDistrict(districtEntity);

        buildingRepository.save(buildingEntity);

        System.out.println("ok");
    }

    @PutMapping(value="/api/building/")
    @Transactional 
    public void updateBuilding(@RequestBody BuildingRequestDTO buildingRequestDTO) {
        BuildingEntity buildingEntity = buildingRepository.findById(buildingRequestDTO.getId()).get();

        buildingEntity.setId(buildingRequestDTO.getId());
        buildingEntity.setName(buildingRequestDTO.getName());
        buildingEntity.setStreet(buildingRequestDTO.getStreet());
        buildingEntity.setWard(buildingRequestDTO.getWard());
        buildingEntity.setManagerName(buildingRequestDTO.getManagerName());
        buildingEntity.setManagerPhoneNumber(buildingRequestDTO.getManagerPhoneNumber());
        buildingEntity.setNumberOfBasement(buildingRequestDTO.getNumberOfBasement());
        buildingEntity.setRentPrice(buildingRequestDTO.getRentPrice());

        DistrictEntity districtEntity = new DistrictEntity();
        districtEntity.setId(buildingRequestDTO.getDistrictId());

        buildingEntity.setDistrict(districtEntity);

        buildingRepository.save(buildingEntity);

        System.out.println("ok");
    }

    @DeleteMapping(value="/api/building/{id}")
    @Transactional
    public void deleteBuilding(@PathVariable Long id) {
        buildingRepository.deleteById(id);
        System.out.println("ok");
    }
}
