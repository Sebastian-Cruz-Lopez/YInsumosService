package com.example.YInsumosService.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "UGTP_TBL_NODO_RECEPCION")
public class NodoRecepcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idnodorecepcion")
    private int idNodoRecepcion;

    @ManyToOne
    @JoinColumn(name = "idnodo")
    private NodoComercial nodoComercial;

    @ManyToOne
    @JoinColumn(name = "idzona")
    private ZonaTarifaria zonaTarifaria;

    public NodoRecepcion() {
    }

    public NodoRecepcion(int idNodoRecepcion, NodoComercial nodoComercial, ZonaTarifaria zonaTarifaria) {
        this.idNodoRecepcion = idNodoRecepcion;
        this.nodoComercial = nodoComercial;
        this.zonaTarifaria = zonaTarifaria;
    }

    // Constructor usado en el service:
    public NodoRecepcion(NodoComercial nodoRecep, ZonaTarifaria zonaIn) {
        this.nodoComercial = nodoRecep;
        this.zonaTarifaria = zonaIn;
    }

    public int getIdNodoRecepcion() {
        return idNodoRecepcion;
    }

    public void setIdNodoRecepcion(int idNodoRecepcion) {
        this.idNodoRecepcion = idNodoRecepcion;
    }

    public NodoComercial getNodoComercial() {
        return nodoComercial;
    }

    public void setNodoComercial(NodoComercial nodoComercial) {
        this.nodoComercial = nodoComercial;
    }

    public ZonaTarifaria getZonaTarifaria() {
        return zonaTarifaria;
    }

    public void setZonaTarifaria(ZonaTarifaria zonaTarifaria) {
        this.zonaTarifaria = zonaTarifaria;
    }

}
