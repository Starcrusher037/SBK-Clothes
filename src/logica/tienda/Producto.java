
package logica.tienda;

import logica.tienda.administradordescuentos.Component;
import java.util.List;
import logica.DiscountManager;


public class Producto implements Component{
     
    /* CLASE QUE REPRESENTA UN PRODUCTO O PRENDA, CUENTA CON UN CONSTRUCTOR QUE NO PERMITE CREAR UN OBJETO CON CAMPOS NULOS O
    EN BLANCO Y UN METODO PARA MOSTRAR EL OBJETO*/
    
    private double precio;
    private String nombre,categoria,marca,talla,descripcion;

    public Producto(double precio, String nombre, String categoria, String marca, String talla) {
        if (precio < 0 ) throw new IllegalArgumentException ("El precio ingresado no puede ser negativo");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException ("El nombre no puede estar vacio");
        if (categoria == null || categoria.isBlank()) throw new IllegalArgumentException ("El producto debe pertenecer a una categoria");
        if (marca == null || marca.isBlank()) throw new IllegalArgumentException ("El producto debe tener marca, si no posee asignar marca generica");
        if (talla == null || talla.isBlank()) throw new IllegalArgumentException ("Debes asignar una talla o agregar como standar");
        this.precio = precio;
        this.nombre = nombre;
        this.categoria = categoria;
        this.marca = marca;
        this.talla = talla;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
   
    public double getPrecio() {
        return precio;
    }
   
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getCategoria() {
        return categoria;
    }
  
    public String getMarca() {
        return marca;
    }

    public String getTalla() {
        return talla;
    }
   
    public void mostrarProducto(){
        System.out.printf("%-30s %-25s %-20s%n","Nombre: " + nombre,"Marca: " + marca, "Precio: $" + precio);
    }

    @Override
    public void operacion() {
    }
        
    /*Este metodo se ocupara en el carrito para que ejecute a cada producto ya que nuestro metodo ejecutar es void
     y no nos permite obtener el valor para manipulacion de este*/
    public double obtenerPrecioDescuento(Producto producto,DiscountManager gestor,String cupon){
        boolean activo = false;
        double precioBase = producto.getPrecio();
        double precioDescuento=precioBase;
        double precioF=precioBase;
        if (precioBase>gestor.getBaseParaDescuento()) {
            precioDescuento = precioBase * (100 - gestor.getTasaDescuentoEspecial()) / 100;
        }
        if (precioDescuento<precioBase) precioF = precioDescuento;      
        if (gestor.esCuponValido(cupon) && producto.getCategoria().equalsIgnoreCase(gestor.getCategoriaEnDescuento())) {
            precioDescuento = precioBase * gestor.getDescuentoCupon();
            System.out.println("Se aplico un descuento del 15% por cupon.");
            activo = true;
        } 
        if (precioBase > precioDescuento && activo ==false) {
            System.out.println("Se aplico un descuento del "+gestor.getTasaDescuentoEspecial()+"%");
        }
        if (precioDescuento<precioF) precioF = precioDescuento;
        return precioF;
    }
    
    public static void cargarListaInicial(List<Producto>productos){
            //SE CREAN 5 PRODUCTOS PARA TRABAJAR
        productos.add(new Producto(20000, "Chaqueta Mezclilla", "Chaquetas", "Americancino", "S"));
        productos.add(new Producto(10000, "pantalon buzo", "Pantalones", "Pumba", "M"));
        productos.add( new Producto(15000, "Jeans Bordado", "Pantalones", "Ragatta", "S"));
        productos.add(new Producto(34500, "Parka Soft", "Chaquetas", "ZooPork", "L")); 
        productos.add(new Producto(15690, "Sandalias", "Zapateria", "Zinco", "Standar"));
        productos.add(new Producto(41990, "Zapatillas Running","Zapateria", "Mike", "40"));
        productos.add(new Producto(19990, "Poleron", "Chaquetas", "Pumba", "L"));
        productos.add(new Producto(13990, "Polera", "Verano", "Filla", "Standar"));
        productos.add(new Producto(22990, "Vestido", "Verano", "Limonhada", "S"));
    }
}

