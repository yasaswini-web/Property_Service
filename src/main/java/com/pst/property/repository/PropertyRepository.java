package com.pst.property.repository;

import com.pst.property.entity.PropertyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PropertyRepository extends JpaRepository<PropertyEntity, Long> {
    List<PropertyEntity> findByLocation(String location);

    @Query("select p from PropertyEntity p where p.rent between :minPrice and :maxPrice")
    List<PropertyEntity> getByRent(@Param("minPrice") int minPrice, @Param("maxPrice") int maxPrice);

    List<PropertyEntity> findByOwnerId(long ownerId);
}
