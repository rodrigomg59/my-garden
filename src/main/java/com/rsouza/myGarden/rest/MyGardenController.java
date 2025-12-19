package com.rsouza.myGarden.rest;

import com.rsouza.myGarden.domain.Plant;
import com.rsouza.myGarden.infrastructure.mapper.MyGardenMapper;
import com.rsouza.myGarden.infrastructure.repository.PlantRepository;
import com.rsouza.myGarden.rest.dto.PlantCreateDto;
import com.rsouza.myGarden.rest.dto.PlantDto;
import com.rsouza.myGarden.rest.dto.PlantUpdateDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/plants")
public class MyGardenController {

    private final PlantRepository plantRepository;
    private final MyGardenMapper myGardenMapper;

    public MyGardenController(PlantRepository plantRepository, MyGardenMapper myGardenMapper) {
        this.plantRepository = plantRepository;
        this.myGardenMapper = myGardenMapper;
    }

    @PostMapping
    public ResponseEntity<PlantDto> createPlant(@RequestBody PlantCreateDto plant) {
        // Garante que o ID seja nulo para forçar a criação de um novo registro

        Plant newPlant = myGardenMapper.toEntity(plant);

        Plant savedPlant = plantRepository.save(newPlant);
        
        // Cria a URI para o recurso criado
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedPlant.getId())
                .toUri();
        
        // Retorna a resposta com o status 201 (Created) e a localização do recurso
        return ResponseEntity.created(location).body(myGardenMapper.toDto(savedPlant));
    }
    
    @GetMapping
    public ResponseEntity<List<PlantDto>> getAllPlants() {
        List<Plant> plants = plantRepository.findAll();
        List<PlantDto> plantDtos = plants.stream()
                .map(myGardenMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(plantDtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PlantDto> getPlant(@PathVariable Long id) {
        return plantRepository.findById(id)
                .map(myGardenMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PlantDto> updatePlant(
            @PathVariable Long id,
            @RequestBody PlantUpdateDto plantUpdate) {
        return plantRepository.findById(id)
                .map(existingPlant -> {
                    // Atualiza apenas os campos fornecidos no DTO
                    if (plantUpdate.getName() != null) {
                        existingPlant.setName(plantUpdate.getName());
                    }
                    if (plantUpdate.getScientificName() != null) {
                        existingPlant.setScientificName(plantUpdate.getScientificName());
                    }
                    if (plantUpdate.getType() != null) {
                        existingPlant.setType(plantUpdate.getType());
                    }
                    if (plantUpdate.getDescription() != null) {
                        existingPlant.setDescription(plantUpdate.getDescription());
                    }
                    // Adicione aqui a lógica para characteristics e need se necessário

                    Plant updatedPlant = plantRepository.save(existingPlant);
                    return ResponseEntity.ok(myGardenMapper.toDto(updatedPlant));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlant(@PathVariable Long id) {
        return plantRepository.findById(id)
                .map(plant -> {
                    plantRepository.delete(plant);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
