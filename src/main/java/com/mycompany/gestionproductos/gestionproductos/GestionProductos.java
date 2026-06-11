/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionproductos.gestionproductos;

/**
 *
 * @author Rony Turcios
 */

import java.util.ArrayList;

public class GestionProductos {

  private ArrayList<Producto> productos;

  public GestionProductos()
    {
        productos = new ArrayList<>();
    }
  
  
    //metodo agregar producto
    public void agregarProducto(Producto producto)
{
    productos.add(producto);
}
    //metodo mostrar producto
  public void mostrarProductos()
            
       
{
    for(Producto p : productos)
    {
      System.out.println("Codigo: " + p.getCodigo());
        System.out.println("Nombre: " + p.getNombre());
      System.out.println("Categoria: " + p.getCategoria());
        System.out.println("Precio: " + p.getPrecio());
      System.out.println("Cantidad: " + p.getCantidad());
        System.out.println("------------------------");
    }
}
  
  //eliminar producto
    public void eliminarProducto(String codigo)
{
    for(int i = 0; i < productos.size(); i++)
    {
        if(productos.get(i).getCodigo().equals(codigo))
     {
    productos.remove(i);
            System.out.println("Producto eliminado");
            return;
        }
    }

    System.out.println("Producto no encontrado");
}
    // actualzar productos
    public void actualizarProducto(String codigo,
        String nombre,
       String categoria,
      double precio,
       int cantidad)
{
    for(Producto p : productos)
    {
        if(p.getCodigo().equals(codigo))
        {
            p.setNombre(nombre);
  p.setCategoria(categoria);
            p.setPrecio(precio);
       p.setCantidad(cantidad);
 System.out.println("Producto actualizado");
            return;
        }
    }

    System.out.println("Producto no encontrado");
}
    
    // contar prodctos
    public int contarProductos()
{
    return productos.size();
}
    
 //valor inventario
    public double valorInventario()
{
    double total = 0;

    for(Producto p : productos)
    {
     total = total + (p.getPrecio() * p.getCantidad());
    }

    return total;
}
    
    //producto mas caro
    public Producto productoMasCaro()
{
    if(productos.isEmpty()){
    
        return null;
    }

    Producto caro = productos.get(0);

    for(Producto p : productos)
    {
        if(p.getPrecio() > caro.getPrecio())
        {
     caro = p;
        }
    }

    return caro;
}
    
    // producto mas barato 
    public Producto productoMasBarato()
{
    if(productos.isEmpty())
    {
    return null;
    }

    Producto barato = productos.get(0);

    for(Producto p : productos)
    {
        if(p.getPrecio() < barato.getPrecio())
        {
            barato = p;
        }
    }

    return barato;
}


}