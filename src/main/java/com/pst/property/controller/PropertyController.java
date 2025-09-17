package com.pst.property.controller;

import com.pst.property.entity.PropertyEntity;
import com.pst.property.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/property")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    List<PropertyEntity> list = new ArrayList<>();

    @GetMapping
    public List<PropertyEntity> getProperty() {
        list = propertyService.getAllProperty();
        return list;
    }

    @GetMapping("/{id}")
    public Optional<PropertyEntity> getPropertyById(@PathVariable("id") int propertyId) {
        return propertyService.getPropertyInfoById(propertyId);
    }

    @PostMapping
    public PropertyEntity saveProperty(@RequestBody PropertyEntity propertyEntity) {
        return propertyService.addOrUpdateProperty(propertyEntity);
    }

    @PutMapping("/{id}")
    public String updateProperty(@PathVariable("id") int id, @RequestBody PropertyEntity propertyEntity) {
        propertyEntity.setId(id);
        Optional<PropertyEntity> property = propertyService.getPropertyInfoById(id);
        if (property.isPresent()) {
            propertyService.addOrUpdateProperty(propertyEntity);
            return "Property Updated successfully: " + id;
        } else {
            return "Property Not found with this Id: " + id;
        }

    }

    @DeleteMapping("/{id}")
    public String deleteProperty(@PathVariable("id") int propertyId) {
        return propertyService.deleteProperty(propertyId);
    }

    @GetMapping("/location/{location}")
    public List<PropertyEntity> getByLocation(@PathVariable("location") String location) {
        return propertyService.getByLocation(location);
    }

    @GetMapping(value = "/rent/{minPrice}/{maxPrice}")
    public List<PropertyEntity> getByRent(@PathVariable("minPrice") int minPrice, @PathVariable("maxPrice") int maxPrice) {
        return propertyService.getByRent(minPrice, maxPrice);
    }

    @GetMapping("/ownerId/{ownerId}")
    public List<PropertyEntity> getPropertiesByOwnerId(@PathVariable("ownerId") long ownerId){

        return propertyService.getListByOwnerId(ownerId);
    }

}


