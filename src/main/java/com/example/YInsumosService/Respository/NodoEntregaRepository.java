package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.NodoComercial;
import com.example.YInsumosService.JPA.NodoEntrega;
import com.example.YInsumosService.JPA.ZonaTarifaria;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NodoEntregaRepository extends JpaRepository<NodoEntrega, Integer> {

    Optional<NodoEntrega> findByNodoComercialAndZonaTarifaria(NodoComercial nodoComercial, ZonaTarifaria zonaTarifaria);
}
