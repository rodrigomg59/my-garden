package com.rsouza.myGarden.domain;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "characteristics")
public class Characteristics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "plant_id")
    private Plant plant;

    @Column(name = "lyfe_cycle", length = 50)
    private String lyfeCycle;

    @Column(name = "max_height_cm")
    private Integer maxHeightCm;

    @Column(length = 50)
    private String climate; //transformar em enum
    
    @Column(name = "ideal_soil", length = 100)
    private String idealSoil;
}
