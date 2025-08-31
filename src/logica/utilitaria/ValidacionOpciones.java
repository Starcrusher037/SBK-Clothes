
package logica.utilitaria;

import java.util.InputMismatchException;
import java.util.Scanner;


public class ValidacionOpciones {
    
    
    //VALIDA UN NUMERO ENTERO, EN ESTE CASO SIRVE PARA VALIDAR LAS OPCIONES DEL USUARIO
    public static int validarOpcion(Scanner sc,int minimo, int maximo){
        System.out.println("\nIngresa el numero de tu eleccion");
        int opcion;
        while (true){
            try {
                opcion = sc.nextInt();
                sc.nextLine();
                if (opcion >= minimo && opcion <= maximo) break;
                else System.out.println("Debes ingresar un numero valido entre "+minimo+" y "+maximo);
            } catch (InputMismatchException e) {
                System.out.println("Debes ingresar un caracter valido");
                sc.nextLine();
            }
        }
        return opcion;
    }
    
    
     //Verifica caracteres y longitud del rut
    public  static int verificarRut(Scanner sc){
        int rutCliente;
        String rutC;
        String pase = "";
        System.out.println("Ingrese el RUT sin puntos ni digito verificador.");
        do {
            rutCliente = validarOpcion(sc,0,999999999);
            rutC = String.valueOf(rutCliente);
            if (rutC.length() == 7 || rutC.length() == 8) pase = "valido";
            else System.out.println("\nEl Rut debe contener entre 7 y 8 digitos\nVuelva a intentarlo");
        }while (!pase.equals("valido"));
        return rutCliente;
    }
     //Calcula el digito verificador y devuelve rut completo
    public static String calcularDV(int rutCliente){
        String digitoVerificador;
        String rutC = (String.valueOf(rutCliente));
        int suma = 0;
        int multiplicador = 2;
        while (rutCliente > 0) {
            int digito = rutCliente % 10;
            suma += digito * multiplicador;
            rutCliente /= 10;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }
        int resto = 11 - (suma % 11);
        if (resto == 11)  digitoVerificador = "0";
         else if (resto == 10) digitoVerificador= "k";
        else  digitoVerificador = String.valueOf(resto);
        rutC = rutC+"-"+digitoVerificador;
        return rutC;   
    }    
    
}

