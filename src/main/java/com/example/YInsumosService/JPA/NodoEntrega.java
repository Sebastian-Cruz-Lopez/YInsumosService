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
@Table(name = "UGTP_TBL_NODO_ENTREGA")
public class NodoEntrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idnodoentrega")
    private int idNodoEntrega;

    @ManyToOne
    @JoinColumn(name = "idnodo")
    private NodoComercial nodoComercial;

    @ManyToOne
    @JoinColumn(name = "idzona")
    private ZonaTarifaria zonaTarifaria;

    public NodoEntrega() {
    }

    public NodoEntrega(int idNodoEntrega, NodoComercial nodoComercial, ZonaTarifaria zonaTarifaria) {
        this.idNodoEntrega = idNodoEntrega;
        this.nodoComercial = nodoComercial;
        this.zonaTarifaria = zonaTarifaria;
    }

    public NodoEntrega(NodoComercial nodoEnt, ZonaTarifaria zonaOut) {
        this.nodoComercial = nodoEnt;
        this.zonaTarifaria = zonaOut;
    }

    public int getIdNodoEntrega() {
        return idNodoEntrega;
    }

    public void setIdNodoEntrega(int idNodoEntrega) {
        this.idNodoEntrega = idNodoEntrega;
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
