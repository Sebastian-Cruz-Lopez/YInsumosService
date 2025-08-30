

package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.Tarifa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarifaRepository extends JpaRepository<Tarifa, Integer>{

}
