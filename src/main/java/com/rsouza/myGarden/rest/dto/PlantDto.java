package com.rsouza.myGarden.rest.dto;

import com.rsouza.myGarden.domain.Characteristics;
import com.rsouza.myGarden.domain.Need;
import lombok.*;

@Getter
@Setter
public class PlantDto {
    private Long id;
    private String name;
    private String scientificName;
    private String  Type;
    private String  description;
    private Characteristics characteristics;
    private Need need;
}
