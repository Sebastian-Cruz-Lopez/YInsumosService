
package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.Kardex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KardexRepository extends JpaRepository<Kardex, Integer>{

}
