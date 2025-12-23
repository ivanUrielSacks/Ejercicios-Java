
package empleado;
import empleado.EstadoCivil;
//[E.02] - Empleado
//Diseñar la clase Empleado, cuyos atributos sean su DNI, nombre, apellido, salario base, estado civil (soltero,
//casado, divorciado o viudo) y cantidad de hijos.
//Se sabe que todos los empleados cobran el salario base más un extra del 4% por cada hijo, con un tope de
//hasta 15%. Del salario resultante debe descontarse un 4% en caso de que el estado civil sea soltero.
//Desarrollar el método obtenerSalarioFinal, que no recibe parámetros y que retorna el valor del salario del
//empleado, según lo descrito anteriormente.
//En el método main, instanciar, al menos, tres empleados y probar todos los métodos.
public class Empleado 
{
    private int dni;
    private String nombre;
    private double salarioBase;
    private EstadoCivil estadoCivil;
    private int cantidadHijos;
    final int PORCENTAJE_EXTRA = 4;
    final int PORCENTAJE_TOPE = 15;
    
    public Empleado(int dni, String nombre, double salarioBase, EstadoCivil estadoCivil, int cantidadHijos) 
    {
        this.dni = dni;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.estadoCivil = estadoCivil;
        this.cantidadHijos = cantidadHijos;
    }
    public double obtenerSalarioFinal()
    {
       double salarioAumentado = salarioBase;
       double porcentajeAumento = 0;
       double aumento = 0;
       
       if(cantidadHijos >= 1)
       {
            for(int i = 0; i < cantidadHijos; i++)
            {
                porcentajeAumento += PORCENTAJE_EXTRA;

                if(porcentajeAumento > PORCENTAJE_TOPE)
                {
                     porcentajeAumento = PORCENTAJE_TOPE;
                }
            }
            aumento = salarioBase * (porcentajeAumento / 100);       
            salarioAumentado = salarioBase + aumento;
       }

        
        if(estadoCivil == EstadoCivil.SOLTERO)
        {
            salarioAumentado *= 0.96;
        }

        return salarioAumentado;
    }
    public static void main(String[] args) 
    {
        Empleado juan = new Empleado(43523,"Juan",10000, EstadoCivil.CASADO, 5);
        Empleado maria = new Empleado(23723,"Maria",10000, EstadoCivil.SOLTERO, 2);
        Empleado sandra = new Empleado(93513,"Sandra",10000, EstadoCivil.SOLTERO, 0);
        
        double salario1 = juan.obtenerSalarioFinal();
        double salario2 = maria.obtenerSalarioFinal();
        double salario3 = sandra.obtenerSalarioFinal();
        
        System.out.println("Salario Juan: " + salario1);
        System.out.println("Salario Maria: " + salario2);
        System.out.println("Salario Sandra: " + salario3);
    }


    
}
