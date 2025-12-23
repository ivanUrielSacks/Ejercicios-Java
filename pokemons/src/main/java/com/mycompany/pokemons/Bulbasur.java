
package com.mycompany.pokemons;


public class Bulbasur extends Pokemon implements Planta
{

    public Bulbasur() 
    {
        
    }

    @Override
    protected void atacarPlacaje() 
    {
        System.out.println("Soy Bulbasur y estoy atacando con Placaje ");
    }

    @Override
    protected void atacarArañazo() 
    {
        System.out.println("Soy Bulbasur y estoy atacando con Arañazo ");  
    }

    @Override
    protected void atacarMordisco()
    {
        System.out.println("Soy Bulbasur y estoy atacando con Mordisco ");
    }

    @Override
    public void atacarParalizar() 
    {
        System.out.println("Soy Bulbasur y estoy atacando con Paralizar ");
    }

    @Override
    public void atacarDrenaje()
    {
        System.out.println("Soy Bulbasur y estoy atacando con Drenaje ");
    }

    @Override
    public void atacarHojaAfilada()
    {
        System.out.println("Soy Bulbasur y estoy atacando con Hoja Afilada ");
    }

    @Override
    public void atacarLatigoCepa()
    {
        System.out.println("Soy Bulbasur y estoy atacando Latigo Cepa ");
    }
    
}
