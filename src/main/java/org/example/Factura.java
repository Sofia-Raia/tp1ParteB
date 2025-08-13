package org.example;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class Factura {

    private String letra;
    private int numero;
    private double recargo;
    private String tipoPago;
    private double totalItems;
    private double totalFinal;
    private LocalDate fecha;
    private Cliente cliente;
    private List<DetalleFactura> detalles;

    public Factura(String letra, int numero, String tipoPago, LocalDate fecha) {
        this.letra = letra;
        this.numero = numero;
        this.tipoPago = tipoPago;
        this.fecha = fecha;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public double getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(double totalItems) {
        this.totalItems = totalItems;
    }

    public double getTotalFinal() {
        return totalFinal;
    }

    public void setTotalFinal(double totalFinal) {
        this.totalFinal = totalFinal;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public double buscarArticulo(){

        double total = 0;

        for (DetalleFactura d : detalles) {
            double cantidad = d.getCantidad();
            double precio = d.getArticulo().getPrecio();
            double subtotal = calcularSubTotal(cantidad, precio);
            total += subtotal;
        }
        return total;
    }

    public double calcularRecargo() {
        return recargo;
    }

    public double calcularSubTotal(double cantidad, double precio) {
        double subtotal = cantidad * precio;
        return subtotal;
    }

//    public double calcularTotal() {
//        return 0;
//    }

    @Override
    public String toString() {
        return "Factura{" +
                "letra='" + letra + '\'' +
                ", numero=" + numero +
                ", recargo=" + recargo +
                ", tipoPago='" + tipoPago + '\'' +
                ", totalItems=" + totalItems +
                ", totalFinal=" + totalFinal +
                ", fecha=" + fecha +
                '}';
    }
}
