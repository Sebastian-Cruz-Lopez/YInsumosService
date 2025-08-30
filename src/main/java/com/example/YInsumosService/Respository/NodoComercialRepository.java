package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.NodoComercial;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NodoComercialRepository extends JpaRepository<NodoComercial, Integer> {

    Optional<NodoComercial> findByCodigoNodo(String codigoNodo);
}
