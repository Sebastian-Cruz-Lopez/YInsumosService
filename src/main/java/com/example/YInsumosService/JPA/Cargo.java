package com.example.YInsumosService.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UGTP_TBL_CARGO")
public class Cargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcargo")
    private int idCargo;

    @Column(name = "cargouso")
    private Double CargoUso;
    
    @Column(name = "cargogasexceso")
    private Double CargoGasExceso;
    
    @Column(name = "totalfacturar")
    private Double TotalFacturar;

    public int getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(int idCargo) {
        this.idCargo = idCargo;
    }

    public Double getCargoUso() {
        return CargoUso;
    }

    public void setCargoUso(Double CargoUso) {
        this.CargoUso = CargoUso;
    }

    public Double getCargoGasExceso() {
        return CargoGasExceso;
    }

    public void setCargoGasExceso(Double CargoGasExceso) {
        this.CargoGasExceso = CargoGasExceso;
    }

    public Double getTotalFacturar() {
        return TotalFacturar;
    }

    public void setTotalFacturar(Double TotalFacturar) {
        this.TotalFacturar = TotalFacturar;
    }
    
}
