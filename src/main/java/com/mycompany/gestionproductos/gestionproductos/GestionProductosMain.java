/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionproductos.gestionproductos;

/**
 *
 * @author Rony
 */
import java.util.Scanner;

public class GestionProductosMain {

    public static void main(String[] args)
    {
GestionProductos gestion = new GestionProductos();

Scanner scan = new Scanner(System.in);

int opcion;

String codigo;
String nombre;
String categoria;
double precio;
int cantidad;

// menu
do
{
    System.out.println("Sistema para gestionar productos");
    System.out.println("1. Agregar producto");
    System.out.println("2. Mostrar productos");
    System.out.println("3. Eliminar producto");
    System.out.println("4. Actualizar producto");
    System.out.println("5. Mostrar estadisticas");
    System.out.println("6. Salir");
    System.out.print("Seleccione una opcion del 1 al 6: ");

    opcion = scan.nextInt();
    
    switch(opcion)
{
    case 1:
        scan.nextLine();

    System.out.print("Codigo: ");
    codigo = scan.nextLine();

    System.out.print("Nombre: ");
    nombre = scan.nextLine();

    System.out.print("Categoria: ");
    categoria = scan.nextLine();

    System.out.print("Precio: ");
    precio = scan.nextDouble();

    System.out.print("Cantidad: ");
    cantidad = scan.nextInt();

    Producto producto = new Producto(
           codigo,
        nombre,
           categoria,
            precio,
          cantidad);

    gestion.agregarProducto(producto);

    System.out.println("Producto agregado correctamente");

    break;

    case 2:
        gestion.mostrarProductos();

    break;

    case 3:
        scan.nextLine();

    System.out.print("Ingrese el codigo del producto a eliminar: ");
    codigo = scan.nextLine();

    gestion.eliminarProducto(codigo);

    break;

    case 4:
        scan.nextLine();

    System.out.print("Codigo del producto: ");
    codigo = scan.nextLine();

    System.out.print("Nuevo nombre: ");
    nombre = scan.nextLine();

    System.out.print("Nueva categoria: ");
    categoria = scan.nextLine();

    System.out.print("Nuevo precio: ");
    precio = scan.nextDouble();

    System.out.print("Nueva cantidad: ");
    cantidad = scan.nextInt();

    gestion.actualizarProducto(
            codigo,
            nombre,
            categoria,
            precio,
            cantidad);

    break;

    case 5:
        System.out.println("Total de productos: "
            + gestion.contarProductos());

    System.out.println("Valor total del inventario: "
            + gestion.valorInventario());

    Producto caro = gestion.productoMasCaro();

    if(caro != null)
    {
        System.out.println("Producto mas caro: "
                + caro.getNombre()
                + " - L. "
                + caro.getPrecio());
    }

    Producto barato = gestion.productoMasBarato();

    if(barato != null)
    {
        System.out.println("Producto mas barato: "
                + barato.getNombre()
                + " - L. "
                + barato.getPrecio());
    }

    break;

    case 6:
    System.out.println("Saliendo...");
   break;

    default:
  System.out.println("Opcion no valida");
}

} while(opcion != 6);
    }

}