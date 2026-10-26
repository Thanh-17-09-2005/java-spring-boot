package com.javaweb.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javaweb.model.BuildingDTO;
import com.javaweb.service.BuildingService;;

@RestController
public class BuildingAPI {
    @Autowired 
    private BuildingService buildingService;

    @GetMapping (value="/api/building/")
    public List<BuildingDTO> getBuilding(@RequestParam Map<String, Object> params) {
        return buildingService.findAll(params);
    }
    
    /* 
    private void validate(BuildingDTO buildingDTO) {
        if (buildingDTO.getName() == null || buildingDTO.getName().isEmpty() ||
            buildingDTO.getNumberOfBasement() == null ||
            buildingDTO.getStreet() == null || buildingDTO.getStreet().isEmpty() ||
            buildingDTO.getWard() == null || buildingDTO.getWard().isBlank()) {
                throw new FieldRequireException("Tên tòa/Số tầng hầm/Tên đường/Địa chỉ là null");
            }
    }
    */

    /* 
    @DeleteMapping(value="/api/building/{id}/{name}") 
    public void deleteBuilding(@PathVariable Integer id,
                                @PathVariable String name,
                                @RequestParam(value="ward", required = false) String ward) {
        System.out.println("Da xoa toa nha co id la " + id + " va ten la " + name + " roi nhe!");
        System.out.println(ward);
    }
    */
}
