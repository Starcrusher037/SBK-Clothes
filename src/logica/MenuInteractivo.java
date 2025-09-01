
package logica;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import logica.tienda.Carrito;
import logica.tienda.Cliente;
import logica.tienda.Invoker;
import logica.tienda.Producto;
import logica.utilitaria.Menu;
import logica.utilitaria.ValidacionOpciones;


public class MenuInteractivo {
   
    public void ejecutarMenu(Scanner sc,Invoker controlador){
        DiscountManager gestor = DiscountManager.getInstance();
        List<Producto> productos = new ArrayList <>();
        Carrito miCarrito = new Carrito();
        Cliente cliente = new Cliente();
        
        //Se agregan productos para realizar el ejemplo y trabajar con el programa.
        Producto.cargarListaInicial(productos);
          
         System.out.println("___BIENVENIDOS A LA TIENDITA DE ROPA DE DUOC-UC___");
        while (true){
            Menu.mostrarMenu();
            int eleccionCategoria = ValidacionOpciones.validarOpcion(sc, 1, 6);
            switch (eleccionCategoria){
                case 1:// SE MUESTRAN LOS PRODUCTOS EN LA LISTA RECORRIENDO CON UN FOR (PRODUCTOS EN STOCK)
                    System.out.println("                       __PRODUCTOS EN STOCK__");
                    int i =1;
                    for (Producto p :productos){
                        System.out.print("Prod # "+i+"   ");
                        p.mostrarProducto();
                        i++;
                    }
                    break;
                    
                case 2://Aqui ejecutamos los command
                    System.out.print("Considera el # del producto,");
                    int productoEscogido = ValidacionOpciones.validarOpcion(sc, 1, 10)-1;
                    System.out.println("Ahora escoge la accion a aplicar sobre el producto");
                    System.out.println("\n1._Aplicar un cupon de descuento\n2._Aplicar descuento de categoria\n3._Mostrar detalle del producto");
                    controlador.ejecutarComando(productos.get(productoEscogido),sc);
                    break;
                    
                case 3:
                    
                    System.out.print("Considera el # del producto,");
                    productoEscogido = ValidacionOpciones.validarOpcion(sc, 1, productos.size())-1;
                    miCarrito.agregarProductos(productos.get(productoEscogido));
                     if (miCarrito.getProductos().size() <2) cliente.crearClienteTemporal(cliente, sc);
                    cliente.mostrarCliente();
                    miCarrito.mostrarCarrito(gestor,"invierno2025");//ASUMIMOS QUE TIENEN EL CODIGO COORECTO
                    
                    break;
                case 4:
                    miCarrito.eliminarProducto(sc);
                    break;
                    
                case 5: //Simular pago para vaciar carrito, ingresamos un codigo valido para simular
                    System.out.println("Para el cliente:");
                    cliente.mostrarCliente();
                    System.out.println("El total a pagar por tu carrito es de: $"+miCarrito.obtenerTotal(gestor,"invierno2025"));
                    System.out.println("Procesando pago...");
                    System.out.println("Pago aceptado.");
                    //CARRITO VACIADO PARA EL PROXIMO CLIENTE
                    miCarrito.vaciarCarrito();
                    break;
                    
                case 6:
                    System.out.printf("%60s\n","SALIENDO DEL PROGRAMA...");
                    return;
                
                default:
                    System.out.println("Opcion no valida");
            }
        }
              
    }
}
