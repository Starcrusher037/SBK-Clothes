
package logica.tienda.administradordescuentos;

import logica.tienda.administradordescuentos.Decorator;
import logica.DiscountManager;
import logica.tienda.Producto;

public class DescuentoSegunPrecio extends Decorator {
    
    public DescuentoSegunPrecio() {}

    //ejecuta el descuento si el valor del producto supero el valor ingresado en el singleton
    @Override
    public void ejecutar(Producto producto) {
        DiscountManager gestor = DiscountManager.getInstance();
        double precioBase = producto.getPrecio();
        if (precioBase>gestor.getBaseParaDescuento()){
            double precioDescuento = precioBase * (100 - gestor.getTasaDescuentoEspecial()) / 100;
            System.out.println("Se aplicó un descuento del " + gestor.getTasaDescuentoEspecial() + "% por temporada.");
            System.out.println("El precio a pagar es de $"+precioDescuento);
        }
    }   
}
