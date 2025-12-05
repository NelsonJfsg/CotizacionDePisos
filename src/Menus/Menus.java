package Menus;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import Calculadora.*;

public class Menus {

  // Clase para leer teclado.
  private static BufferedReader Input = new BufferedReader(new InputStreamReader(System.in));

  public static void MainMenu () throws IOException {

        System.out.println("Deseas iniciar la cotización?: Y/N");
        
        String cotizacionIniciada = Input.readLine();

        switch (cotizacionIniciada.toLowerCase()) {
            case "y":
                // Inicia
                MenuSuperficie();
                break;
            case "n":
                System.out.println("Gracias por usar el cotizador….aplicación cerrada…");
                break;
            default:
                System.out.println("Opcion no valida...");
                MainMenu();
                break;
        }


    }     

    public static void MenuSuperficie() throws IOException {

        String opcionSeleccionada = ""; 
        
        CalculoCotizacion calculoCotizacion = new CalculoCotizacion();

        System.out.println("Indique por favor qué forma tiene la superficie en la cual se instalará el piso:");
        System.out.println("1. Cuadrada/Rectangular"); 
        System.out.println("2. Triangular");
        System.out.println("3. Circular");
        System.out.println("4. Pentagonal");
        System.out.println("5. Elipsoidal");
        System.out.println("Cual es la forma? ");
        
        // Recibe el valor
        opcionSeleccionada = Input.readLine();

        if (
            opcionSeleccionada.equals("1")  || 
            opcionSeleccionada.equals("2")  || 
            opcionSeleccionada.equals("3")  || 
            opcionSeleccionada.equals("4")  || 
            opcionSeleccionada.equals("5")  
        ) {
            calculoCotizacion.CalcularCotizacion(opcionSeleccionada);
        }else{
            System.out.println("Opcion no valida...");
            MenuSuperficie();
        }

    }

}