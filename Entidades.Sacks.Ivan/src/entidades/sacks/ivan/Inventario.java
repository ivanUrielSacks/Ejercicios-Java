
package entidades.sacks.ivan;
import java.util.*;

public class Inventario 
{
    private int capacidad;
    private List<Producto> productos;

    public Inventario()
    {
        this.capacidad = 3;
        this.productos = new ArrayList<>();
    }

    public Inventario(int capacidad)
    {
        this.capacidad = capacidad;
        this.productos = new ArrayList<>();
    }

    public boolean sonIguales(Producto p) 
    {
        for (Producto prod : productos) 
        {
            if (prod.equals(p)) return true;
        }
        return false;
    }

    public void agregar(Producto p)
    {
        if (productos.size() >= capacidad) 
        {
            System.out.println("Agregacion fallida .Inventario lleno.");
        } 
        else if (sonIguales(p)) 
        {
            System.out.println("Agregacion fallida. Producto ya existente.");
        } 
        else
        {
            productos.add(p);
            System.out.println("Producto agregado: " + p.nombre);
        }
    }

    private double getPrecio(TipoProducto tipo) 
    {
        double total = 0;
        for (Producto p : productos) 
        {
            if (tipo == TipoProducto.ALIMENTICIOS && p instanceof ProductoAlimenticio) total += p.getPrecio();
            else if (tipo == TipoProducto.ELECTRONICOS && p instanceof ProductoElectronico) total += p.getPrecio();
            else if (tipo == TipoProducto.TODOS) total += p.getPrecio();
        }
        return total;
    }

    public double getPrecioDeAlimenticios() 
    {
        return getPrecio(TipoProducto.ALIMENTICIOS);
    }

    public double getPrecioDeElectronicos() 
    {
        return getPrecio(TipoProducto.ELECTRONICOS);
    }

    public double getPrecioTotal() 
    {
        return getPrecio(TipoProducto.TODOS);
    }

    public static String mostrar(Inventario inv)
    {
        StringBuilder sb = new StringBuilder("Inventario:\n");
        for (Producto p : inv.productos) 
        {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}