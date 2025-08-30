package com.example.YInsumosService.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UGTP_TBL_NODO_COMERCIAL")
public class NodoComercial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idnodo")
    private int idNodo;

    @Column(name = "codigonodo")
    private String codigoNodo;

    @Column(name = "descripcionnodo")
    private String descripcionNodo;

    public NodoComercial() {
    }

    public NodoComercial(String codigoNodo, String descripcionNodo) {
        this.codigoNodo = codigoNodo;
        this.descripcionNodo = descripcionNodo;
    }

    public int getIdNodo() {
        return idNodo;
    }

    public void setIdNodo(int idNodo) {
        this.idNodo = idNodo;
    }

    public String getCodigoNodo() {
        return codigoNodo;
    }

    public void setCodigoNodo(String codigoNodo) {
        this.codigoNodo = codigoNodo;
    }

    public String getDescripcionNodo() {
        return descripcionNodo;
    }

    public void setDescripcionNodo(String descripcionNodo) {
        this.descripcionNodo = descripcionNodo;
    }

}
