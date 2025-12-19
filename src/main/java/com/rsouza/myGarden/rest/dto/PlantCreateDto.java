package com.rsouza.myGarden.rest.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "PlantCreateDto", description = "Data transfer object for creating a new plant")
public class PlantCreateDto {
    @Schema(description = "Common name of the plant")
    private String name;
    
    @Schema(description = "Scientific name of the plant")
    private String scientificName;
    
    @Schema(description = "Type of the plant (e.g., Flower, Tree, Herb)")
    private String type;
    
    @Schema(description = "Description of the plant")
    private String description;

    @Schema(description = "Characteristics of the plant")
    private CharacteristicsCreateDto characteristics;

    @Schema(description = "Needs of the plant")
    private NeedCreateDto need;
}
