package logica;

import java.util.Scanner;
import logica.tienda.administradordescuentos.DescuentoCupon;
import logica.tienda.administradordescuentos.DescuentoSegunPrecio;
import logica.tienda.Invoker;
import logica.tienda.administradordescuentos.MostrarDetalleProducto;


public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // AQUI DEBEMOS CREAR EL "CONTROL REMOTO" EL INVOKER QUE ADMINISTRARA LAS ACCIONES
        Invoker controlador = new Invoker();
        controlador.agregarComandos(new DescuentoCupon(sc));
        controlador.agregarComandos(new DescuentoSegunPrecio());
        controlador.agregarComandos(new MostrarDetalleProducto());
        
        MenuInteractivo menuPrincipal = new MenuInteractivo();
        menuPrincipal.ejecutarMenu(sc, controlador);
        System.out.printf("%58s\n","____HASTA PRONTO____");
    }
}


