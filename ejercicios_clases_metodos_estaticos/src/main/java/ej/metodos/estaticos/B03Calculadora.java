
package ej.metodos.estaticos;

public class B03Calculadora 
{
    private static boolean validar(double operador)
    {
        return operador != 0;
    }
    public static double calcular(double primerOperando, double segundoOperando, char operacion)
    {
       switch (operacion) 
       {
            case '+': 
                return primerOperando + segundoOperando; 
            case '-': 
                return primerOperando - segundoOperando; 
            case '*': 
                return primerOperando * segundoOperando; 
            case '/': 
                if (validar(segundoOperando))
                {
                    return primerOperando / segundoOperando;                     
                }
                else
                {
                    throw new IllegalArgumentException("No se puede dividir un numero por 0");                    
                }
            default:
                throw new IllegalArgumentException("Operación inválida: " + operacion);
       }
     
    }
}
