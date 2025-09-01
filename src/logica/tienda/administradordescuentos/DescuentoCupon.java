
package logica.tienda.administradordescuentos;

import logica.tienda.administradordescuentos.Decorator;
import java.util.Scanner;
import logica.DiscountManager;
import logica.tienda.Producto;

public class DescuentoCupon extends Decorator {
   private Scanner sc;
   
    //CONSTRUCTOR QUE SOLICITA EL COMPONENT Y UN SCANNER PARA EVITAR CREAR UNO CADA VEZ QUE SE APLIQUE EL METODO.
    public DescuentoCupon(Scanner sc) {
        this.sc = sc;
    }
   
    //ejecuta el descuento si el cupon ingresado aplica
    @Override
    public void ejecutar(Producto producto) {
        DiscountManager gestor = DiscountManager.getInstance();
        System.out.println("\nIngresa el cupon de descuento:");
        String cuponIngresado = sc.nextLine().trim();
        double precioBase = producto.getPrecio();
        if (gestor.esCuponValido(cuponIngresado) && producto.getCategoria().equalsIgnoreCase(gestor.getCategoriaEnDescuento())) {
            double precioDescuento = precioBase * gestor.getDescuentoCupon();
            System.out.println("Se aplico un descuento del 15% por cupon.");
            System.out.println("El precio a pagar es de :$"+precioDescuento);
        } else {
            System.out.println("El cupon ingresado no aplica para este producto o no es valido");
        }
    }
  
}
