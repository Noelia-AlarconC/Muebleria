package com.example.muebleria.model;

public abstract class Mueble {
    private String idMueble;
    private String nombreMueble;
    private int stock;
    private int idProveedor;

    public Mueble() {
    }

    public Mueble(String idMueble, String nombreMueble, int stock, int proveedor) {
        this.idMueble = idMueble;
        this.nombreMueble = nombreMueble;
        this.stock = stock;
        this.idProveedor = proveedor;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getNombreMueble() {
        return nombreMueble;
    }

    public void setNombreMueble(String nombreMueble) {
        this.nombreMueble = nombreMueble;
    }

    public String getIdMueble() {
        return idMueble;
    }

    public void setIdMueble(String idMueble) {
        this.idMueble = idMueble;
    }

    abstract double calcularPrecio();


}
