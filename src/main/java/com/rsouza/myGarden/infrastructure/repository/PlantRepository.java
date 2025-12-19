package com.rsouza.myGarden.infrastructure.repository;

import com.rsouza.myGarden.domain.Plant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlantRepository extends JpaRepository<Plant, Long> {
    // Você pode adicionar métodos de consulta personalizados aqui, se necessário
    // Exemplo: List<Plant> findByName(String name);
}
