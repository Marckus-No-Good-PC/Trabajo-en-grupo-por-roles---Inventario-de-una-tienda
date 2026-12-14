package org.inventarioTienda;

public class Producto {
    String codigo, nombre;
    double precio;
    int stock;

    // Constructor
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo=codigo;
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public int getStock() {
        return stock;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean reponer(int cantidad) {
        return cantidad>0;
    }

    public boolean vender(int cantidad) {
        if (cantidad>0 && cantidad < this.stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public boolean aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double resta = this.precio * porcentaje;
            this.precio-=resta;
            return true;
        }
        return false;
    }

    public boolean hayStock() {

        return false;
    }

    public double calcularValorStock() {

        return 0.0;
    }

    public String toString() {
        return this.codigo + " - " +
                " - " + this.nombre +
                " - " + this.precio +
                "€ - " + this.stock + " uds.";
    }
}
