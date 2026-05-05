package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orden_fase")
public class OrdenFase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdOrdenFase")
    private int id;

    @Column(name = "IdOrden")
    private int idOrden;

    @Column(name = "CodigoFase", length = 15)
    private String codigoFase;

    @Column(name = "NumeroFase")
    private int numeroFase;

    @Column(name = "CantidadEntrada")
    private int cantidadEntrada;

    @Column(name = "CantidadOK")
    private Integer cantidadOK;

    @Column(name = "CantidadDefecto")
    private Integer cantidadDefecto;

    @Column(name = "FechaFin")
    private java.time.LocalDate fechaFin;

    @Column(name = "IdEmpleado")
    private Integer idEmpleado;

    @Column(name = "Estado", length = 20)
    private String estado;

    public OrdenFase() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdOrden() { return idOrden; }
    public void setIdOrden(int idOrden) { this.idOrden = idOrden; }
    public String getCodigoFase() { return codigoFase; }
    public void setCodigoFase(String codigoFase) { this.codigoFase = codigoFase; }
    public int getNumeroFase() { return numeroFase; }
    public void setNumeroFase(int numeroFase) { this.numeroFase = numeroFase; }
    public int getCantidadEntrada() { return cantidadEntrada; }
    public void setCantidadEntrada(int cantidadEntrada) { this.cantidadEntrada = cantidadEntrada; }
    public Integer getCantidadOK() { return cantidadOK; }
    public void setCantidadOK(Integer cantidadOK) { this.cantidadOK = cantidadOK; }
    public Integer getCantidadDefecto() { return cantidadDefecto; }
    public void setCantidadDefecto(Integer cantidadDefecto) { this.cantidadDefecto = cantidadDefecto; }
    public java.time.LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(java.time.LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public Integer getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(Integer idEmpleado) { this.idEmpleado = idEmpleado; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}