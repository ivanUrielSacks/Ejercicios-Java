
package entidades.sacks.ivan;
import java.util.*;

public abstract class Producto 
{
    protected Proveedor proveedor;
    protected int cantidadEnStock;
    protected String nombre;
    protected float precio;
    protected static Random generadorDeStock;

    static 
    {
        Producto.generadorDeStock = new Random();
    }

    public Producto(String nombre, float precio, Proveedor proveedor) 
    {
        this.nombre = nombre;
        this.precio = precio;
        this.proveedor = proveedor;
        this.cantidadEnStock = 0;
    }

    public Producto(String nombre, float precio, String nombreProveedor, String contactoProveedor) 
    {
        this(nombre, precio, new Proveedor(nombreProveedor, contactoProveedor));
    }

    public int getCantidadEnStock() 
    {
        if (cantidadEnStock == 0) {
            cantidadEnStock = 10 + generadorDeStock.nextInt(491); // 10 a 500
        }
        return cantidadEnStock;
    }

    public float getPrecio() 
    {
        return precio;
    }

    private static String mostrar(Producto p)
    {
        return "Producto: " + p.nombre + ", Precio: " + p.precio + ", Stock: " + p.getCantidadEnStock()
                + ", Proveedor: " + p.proveedor.getInformacionProveedor();
    }

    public static boolean sonIguales(Producto p1, Producto p2) 
    {
        return p1.nombre.equals(p2.nombre) && Proveedor.sonIguales(p1.proveedor, p2.proveedor);
    }

    @Override
    public boolean equals(Object obj)
    {
        if (!(obj instanceof Producto)) return false;
        return sonIguales(this, (Producto) obj);
    }

    @Override
    public String toString()
    {
        return mostrar(this);
    }
}