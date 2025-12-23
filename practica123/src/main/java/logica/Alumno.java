
package logica;


public class Alumno 
{
    private int id;
    String nombre;
    String apellido;

    public Alumno(int id, String nombre, String apellido) 
    {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public int getId() 
    {
        return id;
    }
    
   public void datos_alumno()
   {
       System.out.println("Nombre: " + nombre + " ID: " + id + " Apellido: " + apellido);
   }
    
}
