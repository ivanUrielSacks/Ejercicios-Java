

package com.mycompany.pokemons;

public abstract class Pokemon
{
    protected int  num_pokedex;
    protected String  nombrePokemon;
    protected Double  pesoPokemon;
    protected String sexo;
    protected int temporadaQueAparece;


    protected abstract void atacarPlacaje();
    protected abstract void atacarArañazo();
    protected abstract void atacarMordisco();
    
}
