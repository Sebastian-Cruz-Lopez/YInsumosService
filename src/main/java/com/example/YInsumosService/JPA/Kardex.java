package com.example.YInsumosService.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.Date;
import jakarta.persistence.Table;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "UGTP_TBL_KARDEX")
public class Kardex {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idregistro")
    private int idRegistro;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha")
    private Date Fecha;
    
    @Column(name = "cantidadnominadarecepcion")
    private Double CantidadNominadaRecepcion;
    
    @Column(name = "cantidadasignadarecepcion")
    private Double CantidadAsignadaRecepcion;
    
    @Column(name = "cantidadnominadaentrega")
    private Double CantidadNominadaEntrega;
    
    @Column(name = "cantidadasignadaentrega")
    private Double CantidadAsignadaEntrega;
    
    @Column(name = "gasexceso")
    private Double GasExceso;

    @ManyToOne
    @JoinColumn(name = "idusuario")
    private Usuario Usuario;

    @ManyToOne
    @JoinColumn(name = "idcontrato")
    private Contrato Contrato;

    @ManyToOne
    @JoinColumn(name = "idnodorecepcion")
    private NodoRecepcion NodoRecepcion;

    @ManyToOne
    @JoinColumn(name = "idnodoentrega")
    private NodoEntrega NodoEntrega;

    @ManyToOne
    @JoinColumn(name = "idtarifa")
    private Tarifa Tarifa;

    @ManyToOne
    @JoinColumn(name = "idcargo")
    private Cargo Cargo;

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public Date getFecha() {
        return Fecha;
    }

    public void setFecha(Date Fecha) {
        this.Fecha = Fecha;
    }

    public Double getCantidadNominadaRecepcion() {
        return CantidadNominadaRecepcion;
    }

    public void setCantidadNominadaRecepcion(Double CantidadNominadaRecepcion) {
        this.CantidadNominadaRecepcion = CantidadNominadaRecepcion;
    }

    public Double getCantidadAsignadaRecepcion() {
        return CantidadAsignadaRecepcion;
    }

    public void setCantidadAsignadaRecepcion(Double CantidadAsignadaRecepcion) {
        this.CantidadAsignadaRecepcion = CantidadAsignadaRecepcion;
    }

    public Double getCantidadNominadaEntrega() {
        return CantidadNominadaEntrega;
    }

    public void setCantidadNominadaEntrega(Double CantidadNominadaEntrega) {
        this.CantidadNominadaEntrega = CantidadNominadaEntrega;
    }

    public Double getCantidadAsignadaEntrega() {
        return CantidadAsignadaEntrega;
    }

    public void setCantidadAsignadaEntrega(Double CantidadAsignadaEntrega) {
        this.CantidadAsignadaEntrega = CantidadAsignadaEntrega;
    }

    public Double getGasExceso() {
        return GasExceso;
    }

    public void setGasExceso(Double GasExceso) {
        this.GasExceso = GasExceso;
    }

    public Usuario getUsuario() {
        return Usuario;
    }

    public void setUsuario(Usuario Usuario) {
        this.Usuario = Usuario;
    }

    public Contrato getContrato() {
        return Contrato;
    }

    public void setContrato(Contrato Contrato) {
        this.Contrato = Contrato;
    }

    public NodoRecepcion getNodoRecepcion() {
        return NodoRecepcion;
    }

    public void setNodoRecepcion(NodoRecepcion NodoRecepcion) {
        this.NodoRecepcion = NodoRecepcion;
    }

    public NodoEntrega getNodoEntrega() {
        return NodoEntrega;
    }

    public void setNodoEntrega(NodoEntrega NodoEntrega) {
        this.NodoEntrega = NodoEntrega;
    }

    public Tarifa getTarifa() {
        return Tarifa;
    }

    public void setTarifa(Tarifa Tarifa) {
        this.Tarifa = Tarifa;
    }

    public Cargo getCargo() {
        return Cargo;
    }

    public void setCargo(Cargo Cargo) {
        this.Cargo = Cargo;
    }
    
}
