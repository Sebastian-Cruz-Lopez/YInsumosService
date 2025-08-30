package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.ZonaTarifaria;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZonaTarifariaRepository extends JpaRepository<ZonaTarifaria, Integer> {

    Optional<ZonaTarifaria> findByNombreZona(String nombreZona);
}
