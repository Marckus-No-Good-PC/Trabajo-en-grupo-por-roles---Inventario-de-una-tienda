package org.inventarioTienda;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        if (nombre.isEmpty()) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
        if (precio < 0) {
            this.precio = 0;
        } else {
            this.precio = precio;
        }
        if (stock < 0) {
            this.stock = 0;
        } else {
            this.stock = stock;
        }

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
            this.precio = precio;
            return true;
        }
        return false;
    }

    public boolean reponer(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
            return true;
        }
        return false;
    }

    public boolean vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public boolean aplicarDescuento(double porcentaje) {
        if (porcentaje >= 0 && porcentaje <= 100) {
            double discount = precio - (precio * (porcentaje / 100.0));
            this.precio = discount;
            return true;
        }
        return false;
    }

    public boolean hayStock() {
        return this.stock >= 1;
    }

    public double calcularValorStock(int stock, double precio) {
        double valor = precio * stock;
        return valor;
    }

    public String toString() {
        return this.codigo + " - " +
                " - " + this.nombre +
                " - " + this.precio +
                " € - " + this.stock + " uds.";
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}