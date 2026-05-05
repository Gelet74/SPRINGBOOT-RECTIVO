package com.example.demo.model;

public class PedidoRequest {

    private int idCliente;
    private String codigoArticulo;
    private int cantidad;
    private String fechaEntrega;

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getCodigoArticulo() { return codigoArticulo; }
    public void setCodigoArticulo(String codigoArticulo) { this.codigoArticulo = codigoArticulo; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    
    public String getFechaEntrega() {return fechaEntrega; }
    public void setFechaEntrega (String fechaEntrega) {this.fechaEntrega = fechaEntrega;}
    
    
}