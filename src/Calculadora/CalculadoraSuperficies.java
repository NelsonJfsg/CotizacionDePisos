package Calculadora;

public class CalculadoraSuperficies {
  
  // * Cuadrado
  public static double CuadradoArea (double lado) {
    return lado * lado;
  }

  public static double CuadradoPerimetro (double lado) {
    return 4 * lado;
  }

  // * Triangulo
  public static double TrianguloArea (double base, double altura) {
    return ((base * altura) / 2);
  }

  public static double TrianguloPerimetro (double ladoA, double ladoB, double ladoC) {
    return ladoA + ladoB + ladoC;
  }

  // * Circulo
  public static double CirculoArea (double radio) {
    return Math.PI * Math.exp(radio);
  }

  public static double CirculoPerimetro (double radio) {
    return 2 * Math.PI * radio;
  }

  // * Pentagonal
  public static double PentagonalArea (double lado, double apotema) {
    return ((PentagonalPerimetro(lado) * apotema) / 2);
    
  }

  public static double PentagonalPerimetro (double lado) {
    return 5 * lado;
  }

  // * Elipsoidal - Preguntar al maestro formulas correctas
  public static double ElipsoidalArea (double semiEjeMayor, double semiEjeMenor) {
    return Math.PI * semiEjeMayor * semiEjeMenor;
  }

  public static double ElipsoidalPerimetro () {
    return 0;
  }

  
}