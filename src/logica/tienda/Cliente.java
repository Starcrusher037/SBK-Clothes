
package logica.tienda;

import java.util.Scanner;
import logica.utilitaria.ValidacionOpciones;

public class Cliente {
    
    private String nombre,apellido,rut;
    private int edad;

    public Cliente() {
    }
   
    public Cliente(String nombre, String apellido, String rut, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }


    
    public void crearClienteTemporal(Cliente c,Scanner sc){
        System.out.println("Ingrese el primer nombre del cliente");
        String nombre = sc.nextLine();
        System.out.println("Ingrese el primer apellido");
        String apellido = sc.nextLine();
        int rut = ValidacionOpciones.verificarRut(sc);
        String rutCompleto = ValidacionOpciones.calcularDV(rut);
        int edad = ValidacionOpciones.validarOpcion(sc, 18, 80);
        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setRut(rutCompleto);
        c.setEdad(edad);
    }
    
    public void mostrarCliente(Cliente cliente){
        System.out.println("DATOS DEL CLIENTE");
        System.out.println("Nombre: "+ cliente.getNombre()+""+cliente.getApellido());
        System.out.println("Rut: "+cliente.getRut());
        System.out.println("Edad: "+cliente.getEdad());
    }
    
}
