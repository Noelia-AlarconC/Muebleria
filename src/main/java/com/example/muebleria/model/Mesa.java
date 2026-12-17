package com.example.muebleria.model;

public class Mesa extends Mueble implements Armable{

    private String forma;
    private boolean ruedas;
    private String material;

    public Mesa(String idMueble, String nombreMueble, int stock, int proveedor, String forma, boolean ruedas, String material) {
        super(idMueble, nombreMueble, stock, proveedor);
        this.forma = forma;
        this.ruedas = ruedas;
        this.material = material;
    }

    public String getForma() {
        return forma;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }

    public boolean isRuedas() {
        return ruedas;
    }

    public void setRuedas(boolean ruedas) {
        this.ruedas = ruedas;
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
        int precio = 80000;
        if (this.forma == "Cuadrada"){
            precio+=5000;
        }else if (this.forma == "Redonda"){
            precio+=10000;
        }
        if (ruedas) {
            precio+=15000;
        }
        return precio;
    }
}
