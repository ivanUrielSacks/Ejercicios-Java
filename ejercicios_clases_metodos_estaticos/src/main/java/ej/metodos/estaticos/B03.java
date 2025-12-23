
package ej.metodos.estaticos;
import java.util.Scanner;
public class B03      
{    
    public static void main(String[] args) 
    {
//    [B.03] - La calculadora
//    Realizar un programa que permita realizar operaciones matemáticas simples (suma, resta, multiplicación y división).
//    Crear una clase llamada Calculadora que posea dos métodos estáticos (de clase):
//    calcular (público): Recibirá tres parámetros, el primer parámetro será el primer operando, el segundo parámetro será el
//    segundo operando y el tercer y último parámetro será la operación matemática para realizar. El método devolverá el
//    resultado de dicha operación.
//
//    validar (privado): Recibirá como parámetro al segundo operando de la función calcular. Este método se debe utilizar sólo
//    cuando la operación elegida sea la DIVISIÓN. Este método devolverá true si el operando es distinto de cero, false caso
//    contrario.
//    Se le debe pedir al usuario que ingrese dos números y la operación que desea realizar (ingresando el caracter +, -, *, o /).
//    El usuario decidirá cuándo finalizar el programa.    
        Scanner input = new Scanner(System.in);
        boolean seguir = true;
        double total = 0;
        do
        {
            System.out.println("Que operación que desea realizar? (+, -, *, o /) ");
            char operacion = input.nextLine().charAt(0);
            System.out.println("Ingrese el primer operando ");
            double num1 = input.nextDouble();
            System.out.println("Ingrese el segundo operando ");
            double num2 = input.nextDouble();
            
            total = B03Calculadora.calcular(num1, num2, operacion);
            
            System.out.println("El resultado de su operacion es: " + total);
            input.nextLine();
            
            System.out.println("Desea realizar otra operacion? S/N");
            String confirmacion = input.nextLine();
            
            confirmacion = confirmacion.toUpperCase();
            if(confirmacion.equals("S"))
            {
                seguir = true;
            }
            else if(confirmacion.equals("N"))
            {
                seguir = false;
            }
            else
            {
                throw new IllegalArgumentException("Respuesta inválida: solo se acepta S o N");
            }
        }
        while(seguir);
                
    }
}
