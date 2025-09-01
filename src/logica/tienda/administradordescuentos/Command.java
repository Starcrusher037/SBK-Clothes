
package logica.tienda.administradordescuentos;

import logica.tienda.Producto;


public interface Command {
    
    
    public void ejecutar(Producto producto);
}
