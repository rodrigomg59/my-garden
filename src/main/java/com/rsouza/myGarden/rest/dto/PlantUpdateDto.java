package com.rsouza.myGarden.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "PlantUpdateDto", description = "Data transfer object for updating an existing plant")
public class PlantUpdateDto {
    @Schema(description = "Common name of the plant", required = false)
    private String name;
    
    @Schema(description = "Scientific name of the plant", required = false)
    private String scientificName;
    
    @Schema(description = "Type of the plant (e.g., Flower, Tree, Herb)", required = false)
    private String type;
    
    @Schema(description = "Description of the plant", required = false)
    private String description;

    @Schema(description = "Characteristics of the plant", required = false)
    private CharacteristicsCreateDto characteristics;

    @Schema(description = "Needs of the plant", required = false)
    private NeedCreateDto need;
}
