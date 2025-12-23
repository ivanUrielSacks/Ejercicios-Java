
package com.mycompany.ejbasicosjavautn;
import java.util.Scanner;

public class EjBasicosJavaUtn 
{

    public static void main(String[] args)
    {
        double num;
        double numMin = 0;
        double numMax = 0;
        double promedio = 0;
        boolean minFlag = true;
        boolean maxFlag = true;
        
        Scanner input = new Scanner(System.in);
        for(int i=1; i<= 5; i++)
        {
            System.out.println("Ingrese el numero: " + i);
            num = input.nextDouble();
            if(minFlag == true || numMin > num)
            {
                minFlag = false;
                numMin = num;
            }
            if(maxFlag == true || numMax < num)
            {
                maxFlag = false;
                numMax = num;
            }
            promedio += num;
        }
        promedio = promedio / 5;
        System.out.println("El numero mas grande es: " + numMax + " Y el mas chico es: " + numMin
        + "\nY el promedio de los numeros es: " + promedio);

    }
}
//           