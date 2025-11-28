/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuadrilatero;

/**
 *
 * @author Samuel A
 */
public class Rectangulo extends Cuadrilatero {
    
   // El constructor llama correctamente a super(base, altura)
    public Rectangulo(double base, double altura) {
        super(base, altura); 
    }

    @Override
    public double calcularArea() {
        // Usa los getters de Cuadrilatero
        return getBase() * getAltura();
    }

   
}
