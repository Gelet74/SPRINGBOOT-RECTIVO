package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pedido")
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "IdPedido")   
	private Integer idPedido;

    @Column(name = "IdCliente")
    private int idCliente;

    @Column(name = "FechaPedido")
    private LocalDate fechaPedido;

    @Column(name = "FechaEntrega")
    private LocalDate fechaEntrega;

    @Column(name = "Estado")
    private String estado;

    @Column(name = "Total")
    private double total;

    public Pedido() {}

    public int getId() { return idPedido; }
    public void setId(int id) { this.idPedido = id; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public LocalDate getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDate fechaPedido) { this.fechaPedido = fechaPedido; }

    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
