/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuadrilatero;

/**
 *
 * @author Samuel A
 */
abstract class Cuadrilatero  {
    
   // Atributos definidos como private
    private double base;
    private double altura;

    // Constructor con dos argumentos (base y altura)
    public Cuadrilatero(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Métodos Getters públicos para que las subclases puedan acceder a los valores
    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    // Método abstracto (cada subclase debe definir cómo calcular su área)
    public abstract double calcularArea();

}
