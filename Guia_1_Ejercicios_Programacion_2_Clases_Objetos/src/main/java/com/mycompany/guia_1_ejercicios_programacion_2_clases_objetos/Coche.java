
package com.mycompany.guia_1_ejercicios_programacion_2_clases_objetos;


public class Coche 
{
    String marca;
    String modelo;
    double kilometraje;
    double combustibleRestante;

    public Coche(String marca, String modelo, double kilometraje, double combustibleRestante) 
    {
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
        this.combustibleRestante = combustibleRestante;
    }
    
    public double kilometrosPosiblesARecorrer()
    {
        //0.8 Es lo que gasta el auto de combusttible en 1km
        //Devuelve cuantos km puede hacer el auto con el combustible actual
        return combustibleRestante / 0.8;
                
    }
    public void recargarAuto(double litros)
    {
        this.combustibleRestante += litros;
    }
    
    
}
