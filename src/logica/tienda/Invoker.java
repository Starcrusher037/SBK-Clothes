

package logica.tienda;

import logica.tienda.administradordescuentos.Command;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import logica.utilitaria.ValidacionOpciones;


public class Invoker {
    
    private final List<Command> comandos = new ArrayList<>();
    
    public void agregarComandos(Command comando){
        comandos.add(comando);
    }
    
    public void ejecutarTodosComandos(Producto producto){
        for (Command comando : comandos){
            comando.ejecutar(producto);
        }
    }
    
    public void ejecutarComando(Producto producto, Scanner sc){
        int opcion = (ValidacionOpciones.validarOpcion(sc, 1, comandos.size())-1);
        comandos.get(opcion).ejecutar(producto);
    }
    
}