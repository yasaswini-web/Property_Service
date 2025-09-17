package com.pst.property.service;

import com.pst.property.entity.PropertyEntity;
import com.pst.property.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class PropertyService {
    List<PropertyEntity> list = new ArrayList<>();


    @Autowired
    private PropertyRepository propertyRepository;

    public List<PropertyEntity> getAllProperty() {
        list = propertyRepository.findAll();
        return list;
    }

    public Optional<PropertyEntity> getPropertyInfoById(long propertyId) {
        return propertyRepository.findById(propertyId);
    }

    public PropertyEntity addOrUpdateProperty(PropertyEntity propertyEntity) {
        return propertyRepository.save(propertyEntity);
    }

    public String deleteProperty(long id) {
        Optional<PropertyEntity> property = getPropertyInfoById(id);
        if (property.isEmpty()) {
            return "Property Not Found with this Id: " + id;
        } else {
            propertyRepository.deleteById(id);
            return "Property Deleted Successfully with this Id: " + id;
        }
    }

    public List<PropertyEntity> getByLocation(String location) {

        return propertyRepository.findByLocation(location);
    }

    public List<PropertyEntity> getByRent(int minPrice, int maxPrice) {
        return propertyRepository.getByRent(minPrice, maxPrice);
    }

    public List<PropertyEntity> getListByOwnerId(long ownerId) {
        return propertyRepository.findByOwnerId(ownerId);
    }
}
