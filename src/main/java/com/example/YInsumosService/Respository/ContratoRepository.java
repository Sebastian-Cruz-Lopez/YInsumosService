package com.example.YInsumosService.Respository;

import com.example.YInsumosService.JPA.Contrato;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Integer> {

    Optional<Contrato> findByNumeroContrato(String numeroContrato);
}
