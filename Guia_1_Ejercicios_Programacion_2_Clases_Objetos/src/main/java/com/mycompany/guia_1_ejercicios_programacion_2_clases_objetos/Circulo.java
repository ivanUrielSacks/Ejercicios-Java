
package com.mycompany.guia_1_ejercicios_programacion_2_clases_objetos;


public class Circulo
{
    double radio;

    public Circulo(double radio) 
    {
        this.radio = radio;
    }
    
    public double calcularArea()
    {
        return 3.1416 * (radio * radio);
    }
    
    public double calcularCircunfencia()
    {
        return 2 * 3.1416 * radio;
    }
    
    public double escalarCirculo(double escalado)
    {

        return radio * (escalado / 100);
    } 
    
}
