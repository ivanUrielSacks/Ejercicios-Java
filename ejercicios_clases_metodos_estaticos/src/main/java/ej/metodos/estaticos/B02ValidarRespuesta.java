
package ej.metodos.estaticos;
import java.util.Scanner;

public class B02ValidarRespuesta 
{
    public static boolean validarS_N()
    {
        while(true)
        {
            Scanner input = new Scanner(System.in);
            System.out.println("¿Continua?(S/N)");

            String confirmacion = input.nextLine();
            confirmacion = confirmacion.toUpperCase();

            if (confirmacion.equals("S") || confirmacion.equals("N"))
            {
                return confirmacion.equals("S");
            }      
            System.out.println("Ha ocurrido un error, solo se acepta S/N");
        }

    }
}
