
package ej.metodos.estaticos;
import java.util.Scanner;

public class B02 
{
    public static void main(String[] args) 
    {
        
//    Realizar un programa que sume números enteros hasta que el usuario lo determine, por medio de un mensaje
//    “¿Continua?(S/N)”.
//    En el método estático validarS_N() de la clase ValidarRespuesta, se validará el ingreso de opciones.
//    El método NO recibe parámetros y devuelve un valor de tipo booleano, true si se ingresó una “S” y false si se ingresó una
//    “N”.
//    El método deberá validar si otro carácter fue ingresado mostrando un mensaje de error y pidiendo el reingreso del mismo.
        double sumatoria = 0;
        double num = 0;
        Scanner input = new Scanner(System.in);

        do
        {
            System.out.println("Que numero desea sumar? ");
            num = input.nextDouble();
            sumatoria += num;
            System.out.println("Su numero ha sido sumado correctamente");
        }
        while(B02ValidarRespuesta.validarS_N());
            
        System.out.println("Sumatoria: " + sumatoria);
    }

}
