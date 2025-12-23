
package ej.metodos.estaticos;
import java.util.Scanner;

public class B01
{
    public static void main(String[] args) 
    {
//        [B.01] - Validador de rangos
//        Realizar una clase llamada Validadora que posea un método estático llamado validar con la siguiente firma:
//        boolean validar(int valor, int min, int max) ●
//        valor: dato a validar.
//        ● min: mínimo valor incluido.
//        ● max: máximo valor incluido.
//        Pedir al usuario que ingrese 10 números enteros. Validar con el método desarrollado anteriormente que estén dentro del
//        rango -100 y 100.
//        Terminado el ingreso mostrar el valor mínimo ingresado, valor máximo ingresado y el promedio.
//        IMPORTANTE
//        Utilizar variables escalares.
        
        Scanner input = new Scanner(System.in);
        int valorMinIngresado = Integer.MAX_VALUE;
        int valorMaxIngresado = Integer.MIN_VALUE;
        double valorPromedio = 0;
        int numValidos = 0;

        for(int i = 1; i <= 10; i++)    
        {
            System.out.println("Ingrese el " + i + " numero entero");
            int num = input.nextInt();
            if (B01Validadora.validar(num, -100, 100))
            {
                if(num > valorMaxIngresado)
                {
                    valorMaxIngresado = num;
                }
                else if(num < valorMinIngresado)
                {
                    valorMinIngresado = num;
                }
                
                valorPromedio += num;
                numValidos += 1;
            }                 
        }
        
        valorPromedio = valorPromedio/numValidos;
        
        System.out.println("Valor minimo: " + valorMinIngresado);
        System.out.println("Valor maximo: " + valorMaxIngresado);
        System.out.println("Promedio: " + valorPromedio);

    }
}
