package com.example.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "articulo")
public class Articulo {

    @Id
    @Column(name = "ID_ARTICULO")
    private int id;

    @Column(name = "CODIGO", length = 10)
    private String codigo;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "descripcion2")
    private String descripcion2;

    @Column(name = "STOCK")
    private Integer stock;

    @Column(name = "PVP")
    private Double pvp;

    @Column(name = "precio_compra")
    private BigDecimal precioCompra;

    public Articulo() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDescripcion2() { return descripcion2; }
    public void setDescripcion2(String descripcion2) { this.descripcion2 = descripcion2; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Double getPvp() { return pvp; }
    public void setPvp(Double pvp) { this.pvp = pvp; }

    public BigDecimal getPrecioCompra() { return precioCompra; }
    public void setPrecioCompra(BigDecimal precioCompra) { this.precioCompra = precioCompra; }
}