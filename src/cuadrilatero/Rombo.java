/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuadrilatero;

/**
 *
 * @author Samuel A
 */
public class Rombo extends Cuadrilatero{
    
    // base=d1, altura=d2
    public Rombo(double d1, double d2) {
        super(d1, d2);
    }

    @Override
    public double calcularArea() {
        return (getBase() * getAltura()) / 2;
    }
}
