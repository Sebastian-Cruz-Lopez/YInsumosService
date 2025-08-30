package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.NodoComercial;
import com.example.YInsumosService.JPA.NodoRecepcion;
import com.example.YInsumosService.JPA.ZonaTarifaria;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NodoRecepcionRepository extends JpaRepository<NodoRecepcion, Integer> {

    Optional<NodoRecepcion> findByNodoComercialAndZonaTarifaria(NodoComercial nodoComercial, ZonaTarifaria zonaTarifaria);
}
