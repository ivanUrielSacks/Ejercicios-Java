
package entidades.sacks.ivan;
import java.util.*;

public class ProductoAlimenticio extends Producto 
{
    private Categoria categoria;

    public ProductoAlimenticio(String nombre, float precio, Proveedor proveedor, Categoria categoria) 
    {
        super(nombre, precio, proveedor);
        this.categoria = categoria;
    }

    @Override
    public boolean equals(Object obj) 
    {
        if (!(obj instanceof ProductoAlimenticio)) return false;
        ProductoAlimenticio p = (ProductoAlimenticio) obj;
        return super.equals(p) && this.categoria == p.categoria;
    }

    @Override
    public String toString() {
        return super.toString() + ", Categoria: " + categoria;
    }
}