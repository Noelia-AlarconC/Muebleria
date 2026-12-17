package com.example.muebleria.model;

public class Proveedor {
    private int idProveedor;
    private String nombreProveedor;
    private int telefonoContacto;

    public Proveedor() {
    }

    public Proveedor(int idProveedor, String nombreEmpresa, int telefonoContacto) {
        this.idProveedor = idProveedor;
        this.nombreProveedor = nombreEmpresa;
        this.telefonoContacto = telefonoContacto;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    public void setNombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public int getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(int telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String toString() {
        return nombreProveedor;
    }
}
