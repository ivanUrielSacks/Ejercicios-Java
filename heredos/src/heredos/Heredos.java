
package heredos;

public abstract class Heredos
{
    public abstract void afinar();

    public static void main(String[] args)
    {
        Violin instrumento1 = new Violin();
        Trompeta instrumento2 = new Trompeta();

        instrumento1.afinar();
        instrumento2.afinar();

    }
    
}
