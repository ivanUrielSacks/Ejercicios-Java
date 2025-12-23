
package com.mycompany.guia_1_ejercicios_programacion_2_clases_objetos;

/**
 *
 * @author PC
 */
public class Rectangulo
    {
        double ancho;
        double alto;
        
    public Rectangulo(double ancho, double alto)
    {
        this.ancho = ancho;
        this.alto = alto;
    }

    public double calcularArea()
    {
        return this.ancho * this.alto;
    }
    
    public double calcularPerimetro()
    {
        return calcularArea() * 2;
    }
    
    public boolean esCuadrado()
    {
        return this.ancho == this.alto;

    }  
    
    }