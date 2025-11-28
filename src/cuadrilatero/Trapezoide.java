/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuadrilatero;

/**
 *
 * @author Samuel A
 */
public class Trapezoide extends Cuadrilatero{

    // baseMayor se pasa a Cuadrilatero como base
    private double baseMenor;

    // El constructor pide tres parámetros y llama a super con baseMayor y altura
    public Trapezoide(double baseMayor, double baseMenor, double altura) {
        super(baseMayor, altura); 
        this.baseMenor = baseMenor;
    }

    @Override
    public double calcularArea() {
        // Usa getBase() para la base mayor
        return ((getBase() + baseMenor) / 2) * getAltura();
    }

    
}
