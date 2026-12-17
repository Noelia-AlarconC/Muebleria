package com.example.muebleria.model;

public class Sofa extends Mueble {

    private int plazas;
    private boolean reclinable;

    public Sofa (String idMueble, String nombreMueble, int stock, int proveedor, int plazas, boolean reclinable) {
        super (idMueble, nombreMueble, stock, proveedor);
        this.plazas = plazas;
        this.reclinable = reclinable;
    }

    public int getPlazas() {
        return plazas;
    }

    public void setPlazas(int plazas) {
        this.plazas = plazas;
    }

    public boolean isReclinable() {
        return reclinable;
    }

    public void setReclinable(boolean reclinable) {
        this.reclinable = reclinable;
    }

    @Override
    double calcularPrecio() {
        int precio = 250000;
        precio+=(this.plazas-1)*20000;
        if(reclinable){
            precio+= 40000;
        }
        return precio;
    }
}
