
package com.mycompany.guia_1_ejercicios_programacion_2_clases_objetos;

public class Persona 
{
    String nombre;
    int edad;
    double altura;

    public Persona(String nombre, int edad, double altura)
    {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
    }
    
    public boolean mayorDeEdad()
    {
        return edad >= 18;
    }
    
    public double indiceMasaCorporal(double peso)
    {
        return peso / (altura * altura);
    }
    
}
