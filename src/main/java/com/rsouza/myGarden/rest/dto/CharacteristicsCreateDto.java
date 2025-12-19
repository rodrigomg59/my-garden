package com.rsouza.myGarden.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Characteristics of the plant")
public class CharacteristicsCreateDto {
    @Schema(description = "Life cycle of the plant")
    private String lyfeCycle;

    @Schema(description = "Maximum height of the plant")
    private Integer maxHeightCm;

    @Schema(description = "Climate of the plant")
    private Integer climate;

    @Schema(description = "Ideal soil of the plant")
    private String idealSoil;
}
