
package com.mycompany.pokemons;


public class Charmander extends Pokemon implements Fuego
{

    public Charmander()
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
        System.out.println("Soy Bulbasur y estoy atacando Mordisco ");
    }

    @Override
    public void atacarPunioFuego() 
    {
        System.out.println("Soy Bulbasur y estoy atacando con Punio Fuego ");
    }

    @Override
    public void atacarAscuas()
    {
        System.out.println("Soy Bulbasur y estoy atacando con Ascuas ");
    }

    @Override
    public void atacarLanzallamas() 
    {
        System.out.println("Soy Bulbasur y estoy atacando con Lanzallamas ");
    }
    
}
