package com.pst.property.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "property")
@Data
public class PropertyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "property_id")
    private long id;
    private String name;
    private String type;
    private String location;
    private Double rent;
    private Double advance;
    private String size;
    private String eminities;
    private String details;
    private long ownerId;
}


