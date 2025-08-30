

package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CargoRepository extends JpaRepository<Cargo, Integer>{

}
