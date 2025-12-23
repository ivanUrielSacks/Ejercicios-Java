
package com.mycompany.ejbasicosjavautn2;
import java.util.Scanner;
public class EjBasicosJavaUtn2 
{

    public static void main(String[] args) 
    {
        double res2;
        double res3;
        double num;
        
        System.out.println("Ingrese un numero: ");
        Scanner input = new Scanner(System.in);
        num = input.nextDouble();
        while(num == 0)
        {
            System.out.println("ERROR. Reingresar numero");
            num = input.nextDouble();
        }
        
        res2 = Math.pow(num,2);
        res3 = Math.pow(num,3);

        System.out.println("El cuadro del numero es: " + res2 +
        "\n Y el cubo es: " + res3);
    }
}
