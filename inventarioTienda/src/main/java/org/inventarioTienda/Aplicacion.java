package org.inventarioTienda;

import java.util.ArrayList;
import java.util.Scanner;

public class Aplicacion {
    public static void main(String[] args) {
        ArrayList<Producto> cosas = new ArrayList<Producto>();
        cosas.add(new Producto("aa", "Ventilador", 20.00, 10));
        cosas.add(new Producto("bb", "Raton", 13.00, 10));
        cosas.add(new Producto("cc", "Caja", 33.00, 10));
        Scanner entrada = new Scanner(System.in);
        boolean salir = false;
        int opcion = 0;
        while (salir == false) {
            System.out.println("|--------Menu--------|");
            System.out.println("1. Listar productos");
            System.out.println("2. Añadir producto");
            System.out.println("3. Vender unidades");
            System.out.println("4. Reponer stock");
            System.out.println("5. Aplicar descuento");
            System.out.println("6. Valor total del inventario");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    for (int index = 0; index < cosas.size(); index++) {
                        System.out.println(cosas.get(index));
                    }
                    break;

                case 2:
                    System.out.println("Dime el codigo del producto");
                    String codigo = entrada.nextLine();
                    System.out.println("Dime el nombre del producto");
                    String nombre = entrada.nextLine();
                    System.out.println("Dime el precio del producto");
                    double precio = entrada.nextDouble();
                    System.out.println("Dime el stock del producto");
                    int stock = entrada.nextInt();
                    Producto p = new Producto(codigo, nombre, precio, stock);
                    cosas.add(p);
                    System.out.println("Producto creado correctamente");
                    break;

                case 3:
                    System.out.println("Cual es el codigo del producto que quieres vender?");
                    String borrar = entrada.nextLine();
                    System.out.println("Cuantas unidades quieres vender?");
                    int unidades_vender = entrada.nextInt();
                    boolean encontrado = false;
                    for (int index = 0; index < cosas.size(); index++) {
                        if (cosas.get(index).getCodigo().equals(borrar)) {
                            encontrado = true;

                            if (cosas.get(index).vender(unidades_vender)) {
                                System.out.println("Venta realizada correctamente");
                            } else {
                                System.out.println("No hay suficiente stock o la cantidad no es valida");
                            }

                            break;
                        }
                    }

                    if (encontrado == false) {
                        System.out.println("Producto no encontrado");
                    }
                    break;

                case 4:
                    System.out.println("Cual es el codigo del producto que quieres reponer?");
                    String añadir_stock = entrada.nextLine();

                    System.out.println("Cuanto stock quieres añadir?");
                    int stock_añadido = entrada.nextInt();
                    encontrado = false;
                    for (int index = 0; index < cosas.size(); index++) {
                        if (cosas.get(index).getCodigo().equals(añadir_stock)) {
                            encontrado = true;
                            if (cosas.get(index).reponer(stock_añadido)) {
                                System.out.println("Stock añadido correctamente");
                            } else {
                                System.out.println("La cantidad debe ser mayor que 0");
                            }

                            break;
                        }
                    }

                    if (encontrado == false) {
                        System.out.println("Producto no encontrado");
                    }
                    break;

                case 5:
                    System.out.println("Cual es el codigo del producto al que quieres aplicar un descuento?");
                    String codigo_descuento = entrada.nextLine();
                    System.out.println("Cual es el porcentaje del descuento?");
                    double porcentaje = entrada.nextDouble();
                    encontrado = false;

                    for (int index = 0; index < cosas.size(); index++) {
                        if (cosas.get(index).getCodigo().equals(codigo_descuento)) {
                            encontrado = true;
                            if (cosas.get(index).aplicarDescuento(porcentaje)) {
                                System.out.println("Descuento aplicado correctamente");
                            } else {
                                System.out.println("El descuento debe estar entre 0 y 100");
                            }

                            break;
                        }
                    }

                    if (encontrado == false) {
                        System.out.println("Producto no encontrado");
                    }
                    break;

                case 6:
                    double precio_total_inventario = 0;
                    for (int index = 0; index < cosas.size(); index++) {
                        Producto producto = cosas.get(index);
                        precio_total_inventario += producto.calcularValorStock(producto.getStock(),
                                producto.getPrecio());
                    }
                    System.out.println("El valor total del inventario son " + precio_total_inventario + " €");
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    salir = true;
                    break;

                default:
                    System.out.println("Esa no es una opcion valida");
                    break;
            }
        }

        entrada.close();
    }
}
