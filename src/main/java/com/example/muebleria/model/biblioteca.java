package com.example.muebleria.model;

public class Biblioteca extends Mueble implements Armable{

    private int cantidadRepisas;
    private boolean puertas;
    private String material;

    public Biblioteca(String idMueble, String nombreMueble, int stock, int proveedor, int cantidadRepisas, boolean puertas, String material) {
        super(idMueble, nombreMueble, stock, proveedor);
        this.cantidadRepisas = cantidadRepisas;
        this.puertas = puertas;
        this.material = material;
    }

    public int getCantidadRepisas() {
        return cantidadRepisas;
    }

    public void setCantidadRepisas(int cantidadRepisas) {
        this.cantidadRepisas = cantidadRepisas;
    }

    public boolean isPuertas() {
        return puertas;
    }

    public void setPuertas(boolean puertas) {
        this.puertas = puertas;
    }

    @Override
    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    double calcularPrecio() {
        int precio = 120000;
        precio+=(this.cantidadRepisas-2)*10000;
        if (puertas){
            precio+=30000;
        }
        return precio;
    }
}
