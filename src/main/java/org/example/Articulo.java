package org.example;

import java.util.List;

public class Articulo {

    private int codigo;
    private String denominacion, unidadDeMedida;
    private double precio;
    //private List<DetalleFactura> detalleFacturas;

    public Articulo(int codigo, String denominacion, String unidadDeMedida, double precio) {
        this.codigo = codigo;
        this.denominacion = denominacion;
        this.unidadDeMedida = unidadDeMedida;
        this.precio = precio;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    public String getUnidadDeMedida() {
        return unidadDeMedida;
    }

    public void setUnidadDeMedida(String unidadDeMedida) {
        this.unidadDeMedida = unidadDeMedida;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Articulo{" +
                "codigo=" + codigo +
                ", denominacion='" + denominacion + '\'' +
                ", unidadDeMedida='" + unidadDeMedida + '\'' +
                ", precio=" + precio +
                '}';
    }
}
