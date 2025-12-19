package com.rsouza.myGarden.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@Schema(name = "NeedCreateDto", description = "Create a new need")
public class NeedCreateDto {
  @Schema(description = "Light level of the plant (e.g., Low, Medium, High)")
  private String light;

  @Schema(description = "Watering frequency of the plant (e.g., Daily, Weekly, Monthly)")
  private String wateringFrequency;

  @Schema(description = "Water amount in milliliters")
  private Integer waterMl;

  @Schema(description = "Minimum temperature for the plant")
  private Integer minTemperature;

  @Schema(description = "Maximum temperature for the plant")
  private Integer maxTemperature;

  @Schema(description = "Fertilizers for the plant")
  private String fertilizers;
}
