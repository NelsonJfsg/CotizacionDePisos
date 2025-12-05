package Calculadora;

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

import Archivos.CartaCotizacion;

public class CalculoCotizacion {

    private static BufferedReader Input = new BufferedReader(new InputStreamReader(System.in));

    // * Variables
    String nombreCliente = "";

    double area = 0;
    double perimetro = 0;
    double precioMetroCuadradoPiso = 0; 
    double precioMetroLinealZoclo = 0; 
    double precioMetroCuadradoPreparacionSuelo = 0; 


    public void CalcularCotizacion(String opcionSeleccionada) throws IOException {

        System.out.println("Ingrese el nombre de la persona que solicita la cotizacion: ");
        nombreCliente = Input.readLine();

        // * Dependiendo de la opcion seleccionada haras los calujclos
        switch (opcionSeleccionada) {
            case "1": // Cuadrada / Rectangular 
                CalcularRectangulo();
                break;

            case "2": // Triangular
                CalcularTriangulo();
                break;

            case "3": // Circular
                CalcularCirculo();
                
                break;
            case "4": // Pentagonal
                CalcularPentagono();

                break;
            case "5": // Elipsoidal

                break;

            default:
                throw new AssertionError();
        }

        System.out.println("Ingrese el precio por metro cuadrado de instalación del piso: ");
        precioMetroCuadradoPiso = Double.parseDouble(Input.readLine());

        System.out.println("Ingrese el precio por metro lineal de instalación del zoclo: ");
        precioMetroLinealZoclo = Double.parseDouble(Input.readLine());

        System.out.println("Ingrese el precio por metro cuadrado de la preparación del suelo: ");
        precioMetroCuadradoPreparacionSuelo = Double.parseDouble(Input.readLine()); 

        // * Falta pedir las descripciones aún
        
        CartaCotizacion.imprimirCotizacion(
            nombreCliente,
            "Cuadrado",
            "Lado",
            area,
            perimetro,
            "Gael Matuz"
        );
    }

    private void CalcularRectangulo() throws IOException {

        System.out.println("Ingrese el lado del cuadrado: ");
        double lado = Double.parseDouble(Input.readLine());

        area = CalculadoraSuperficies.CuadradoArea(lado);
        perimetro = CalculadoraSuperficies.CuadradoPerimetro(lado);
    }

    private void CalcularTriangulo() throws IOException {

        // * Area
        System.out.println("Ingrese el valor de Base: ");
        double base = Double.parseDouble(Input.readLine());

        System.out.println("Ingrese el valor de Altura: ");
        double altura = Double.parseDouble(Input.readLine());

        area = CalculadoraSuperficies.TrianguloArea(base, altura);

        // * Perimetro
        System.out.println("Ingrese el vaor de la medida del ladoA: ");
        double ladoA = Double.parseDouble(Input.readLine());

        System.out.println("Ingrese el vaor de la medida del ladoB: ");
        double ladoB = Double.parseDouble(Input.readLine());

        System.out.println("Ingrese el vaor de la medida del ladoC: ");
        double ladoC = Double.parseDouble(Input.readLine());

        perimetro = ladoA + ladoB + ladoC;

    }
    private void CalcularCirculo() throws IOException {

        System.out.println("Ingresa el radio:");
        double radio = Double.parseDouble(Input.readLine());
        
        // * Area
        area = CalculadoraSuperficies.CirculoArea(radio);        

        // * Perimetro
        perimetro = CalculadoraSuperficies.CirculoPerimetro(radio);

    }
    private void CalcularPentagono() throws IOException {
        
        System.out.println("Ingresa el lado: ");
        double lado = Double.parseDouble(Input.readLine());

        System.out.println("Ingresa la apotema: ");
        double apotema = Double.parseDouble(Input.readLine());

        //* Area 
        area = CalculadoraSuperficies.PentagonalArea(lado, apotema);

        //* Perimetro
        perimetro = CalculadoraSuperficies.PentagonalPerimetro(lado);

    }
}
