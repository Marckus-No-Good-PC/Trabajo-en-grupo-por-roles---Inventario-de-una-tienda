package org.inventarioTienda;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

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

    public boolean setPrecio(double precio) {
        if (precio >= 0) {
            this.precio=precio;
            return true;
        }
        return false;
    }

    public boolean reponer(int cantidad) {
        if (cantidad>0) {
            this.stock += cantidad;
            return true;
        }
        return false;
    }

    public boolean vender(int cantidad) {
        if (cantidad>0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public boolean aplicarDescuento(double porcentaje) {
        if (porcentaje >= 0 && porcentaje <= 100) {
            this.precio=this.precio * (porcentaje / 100.0);
            return true;
        }
        return false;
    }

    public boolean hayStock() {
        return this.stock >= 1;
    }

    public double calcularValorStock() {
        return this.precio * this.stock;
    }

    public String toString() {
        return this.codigo + " - " +
                " - " + this.nombre +
                " - " + this.precio +
                " € - " + this.stock + " uds.";
    }
}
