package com.example.YInsumosService.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UGTP_TBL_TARIFA")
public class Tarifa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtarifa")
    private int idTarifa;

    @Column(name = "tarifaexcesofirme")
    private Double TarifaExcesoFirme;
    
    @Column(name = "tarifausointerrumpible")
    private Double TarifaUsoInterrumpible;

    public int getIdTarifa() {
        return idTarifa;
    }

    public void setIdTarifa(int idTarifa) {
        this.idTarifa = idTarifa;
    }

    public Double getTarifaExcesoFirme() {
        return TarifaExcesoFirme;
    }

    public void setTarifaExcesoFirme(Double TarifaExcesoFirme) {
        this.TarifaExcesoFirme = TarifaExcesoFirme;
    }

    public Double getTarifaUsoInterrumpible() {
        return TarifaUsoInterrumpible;
    }

    public void setTarifaUsoInterrumpible(Double TarifaUsoInterrumpible) {
        this.TarifaUsoInterrumpible = TarifaUsoInterrumpible;
    }
    
}
