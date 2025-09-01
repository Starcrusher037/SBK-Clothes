
package logica.tienda.administradordescuentos;

import logica.tienda.Producto;
import logica.tienda.administradordescuentos.Decorator;


public class MostrarDetalleProducto extends Decorator{

    @Override
    public void ejecutar(Producto producto) {
        System.out.println("\nCategoria:           "+producto.getCategoria());
        System.out.println("Nombre producto:     "+producto.getNombre());
        System.out.println("Marca:               "+producto.getMarca());
        System.out.println("Talla:               "+producto.getTalla());
        System.out.println("Precio:             $"+producto.getPrecio());
    }
            
}
