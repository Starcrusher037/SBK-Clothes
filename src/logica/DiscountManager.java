
package logica;

public class DiscountManager {
    
    /* ESTA CLASE ADMINISTRA LOS ATRIBUTOS QUE PUEDEN SER APLICADOS PARA LOS DECORADORES EN LA APLICACION DE DESCUENTOS
    Y CUENTA CON PATRON SINGLETON PARA ASEGURAR LA MISMA INSTANCIA DE OBJETO.*/
    
    private String categoriaEnDescuento = "chaquetas";
    private  String cuponValido = "invierno2025";
    private final double descuentoCupon = 0.85; //descuento del 15% con cupon valido
    private final int tasaDescuentoEspecial = 5; // valido para productos con un valor >10.000
    private  int baseParaDescuento = 10000;

     //GETTERS  ATRIBUTOS
    public int getBaseParaDescuento() {
        return baseParaDescuento;
    }

    public void setBaseParaDescuento(int baseParaDescuento) {
        this.baseParaDescuento = baseParaDescuento;
    }
    
    
    public String getCategoriaEnDescuento() {    
        return categoriaEnDescuento;
    }

    public void setCategoriaEnDescuento(String categoriaEnDescuento) {    
        this.categoriaEnDescuento = categoriaEnDescuento;
    }

    public int getTasaDescuentoEspecial() {
        return tasaDescuentoEspecial;
    }
    
    public String getCuponValido() {
        return cuponValido;
    }

    public double getDescuentoCupon() {
        return descuentoCupon;
    }
    
    public boolean esCuponValido(String cupon) {
        return cupon != null && cupon.equals(cuponValido);
    }
    
    //INSTANCIA DE CLASE
    private  static DiscountManager instance;

    //CONSTRUCTOR PRIVADO PARA EVITAR LA CREACION DE INSTANCIAS
    private DiscountManager() {
    }
    
    //METODO PARA DEVOLVER INSTANCIA, SI NO EXISTE LA CREA Y DEVUELVE. 
    public static DiscountManager getInstance(){
        if (instance == null) instance = new DiscountManager();
        return instance;
    }
    
  
   


    
}
