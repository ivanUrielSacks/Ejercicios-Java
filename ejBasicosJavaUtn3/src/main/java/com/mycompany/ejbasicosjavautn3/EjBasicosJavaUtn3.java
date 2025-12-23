        /*  Mostrar por pantalla todos los números primos que haya hasta el número que ingrese el usuario por consola.
            Nota: Utilizar estructuras repetitivas, selectivas y la función módulo (%).*/
package com.mycompany.ejbasicosjavautn3;
import java.util.Scanner;

public class EjBasicosJavaUtn3
{

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int num;
        
       
        System.out.println("Ingrese hasta que numero quieres que se muestren los numeros primos ");
        num = input.nextInt();
        for(int i = 3; i <= num; i += 2)
        {
            for(int x = 3; i <= Math.sqrt(i); i += 2)
                {
                    if (!(i % i == 0))   
                    {
                        System.out.println(" " + i);
                    }
                }
        }
    }
}
