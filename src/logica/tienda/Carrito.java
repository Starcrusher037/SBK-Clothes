
package logica.tienda;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import logica.DiscountManager;


public class Carrito {
    
    private List<Producto> productos = new ArrayList<>();

    public List<Producto> getProductos() {
        return productos;
    }
    
    
    public Carrito (){}
    
    //agregar producto
    public void agregarProductos(Producto producto){
        productos.add(producto);
        System.out.println("!!"+producto.getNombre()+ " Agregado correctamente al carrito!!\n");
    }
    
    //eliminar producto
    public void eliminarProducto(Scanner sc){
        if (productos.isEmpty()){
            System.out.println("\nEl carrito se encuentra vacio, no hay productos que se puedan eliminar");
            return;
        }
        System.out.println("\n__PRODUCTOS EN EL CARRITO__");
        for (Producto p : productos) {
            System.out.println("nombre del producto: "+p.getNombre()); 
        }
         System.out.println("Ingresa el nombre del producto que deseas eliminar");
         String productoAEliminar = sc.nextLine();
         for(Producto p : productos){
             if(p.getNombre().trim().equalsIgnoreCase(productoAEliminar)){
                 productos.remove(p);
                 System.out.println("Producto eliminado del carrito");
                 break;
             }else {
                 System.out.println("El nombre ingresado no coincide con ningun producto del carrito");
                 
             }
         }
    }
    
    //mostrar carrito 
    public void mostrarCarrito(DiscountManager gestor,String cupon){
        if (productos.isEmpty()){
            System.out.println("El carrito se encuentra vacio");
            return;
        }
        double total = 0;
        double totalConDescuento=0;
        System.out.println("\n__PRODUCTOS EN EL CARRITO__");
        for (Producto p : productos){
            p.mostrarProducto();
            total += p.getPrecio();
            totalConDescuento += p.obtenerPrecioDescuento(p, gestor, cupon);
        }
        System.out.println("El total de la compra es de : $"+total+" pesos");
        System.out.println("El total de la compra con descuentos aplicados es de :$"+totalConDescuento);
        
    }
    
    public void vaciarCarrito(){
        productos.clear();
    }
    
    public double obtenerTotal(DiscountManager gestor,String cupon){
        double total = 0;
        double totalConDescuento=0;
        for (Producto p : productos){
            total += p.getPrecio();
            totalConDescuento += p.obtenerPrecioDescuento(p, gestor, cupon);
        }
        return totalConDescuento;
    }
}
