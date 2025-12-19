package com.rsouza.myGarden.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "needs")
public class Need {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "plant_id")
    private Plant plant;

    @Column(length = 50)
    private String light;

    @Column(name = "watering_frequency", length = 50)
    private String wateringFrequency;
    
    @Column(name = "water_ml")
    private Integer waterMl;
    
    @Column(name = "min_temperature")
    private Integer minTemperature;
    
    @Column(name = "max_temperature")
    private Integer maxTemperature;

    @Column(length = 100)
    private String fertilizers;
}
