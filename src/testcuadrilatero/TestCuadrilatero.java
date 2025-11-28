/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testcuadrilatero;

import cuadrilatero.Cuadrado;
import cuadrilatero.Rectangulo;
import cuadrilatero.Rombo;
import cuadrilatero.Trapezoide;

/**
 *
 * @author Samuel A
 */
public class TestCuadrilatero {
    
    // Constructor simple
    public TestCuadrilatero() {
        System.out.println("Inicializando TestCuadrilatero...");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println("--- Test de Calculo de Areas de Cuadrilateros ---");

        // CORRECCIÓN: Instanciación correcta con los parámetros requeridos
        Rectangulo rectangulo = new Rectangulo(12.0, 6.0);
        Cuadrado cuadrado = new Cuadrado(8.0);
        Trapezoide trapezoide = new Trapezoide(10.0, 4.0, 5.0); 
        Rombo rombo = new Rombo(16.0, 8.0); 

        System.out.println("\nArea del Rectangulo (12x6): " + rectangulo.calcularArea()); // Esperado: 72.0
        System.out.println("Area del Cuadrado (Lado 8): " + cuadrado.calcularArea()); // Esperado: 64.0
        System.out.println("Area del Trapezoide: " + trapezoide.calcularArea()); // Esperado: 35.0
        System.out.println("Area del Rombo: " + rombo.calcularArea()); // Esperado: 64.0
    
    }
    
}
