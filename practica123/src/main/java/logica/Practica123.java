
package logica;

/**
 *
 * @author PC
 */
public class Practica123 {

    public static void main(String[] args) 
    {
        Alumno alumno1 = new Alumno(1, "Juan", "Sacks");
        alumno1.datos_alumno();
        System.out.println(alumno1.getId());
        
        Estado alumno1_estado = new Estado(1, "Juan", "Pax", 5);
        alumno1_estado.datos_alumno();

    }
}
