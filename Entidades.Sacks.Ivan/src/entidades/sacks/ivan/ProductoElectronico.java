
package entidades.sacks.ivan;

public class ProductoElectronico extends Producto
{
    private Garantia garantia;

    public ProductoElectronico(String nombre, float precio, Proveedor proveedor, Garantia garantia) {
        super(nombre, precio, proveedor);
        this.garantia = garantia;
    }

    @Override
    public boolean equals(Object obj) 
    {
        if (!(obj instanceof ProductoElectronico)) return false;
        ProductoElectronico p = (ProductoElectronico) obj;
        return super.equals(p) && this.garantia == p.garantia;
    }

    @Override
    public String toString() {
        return super.toString() + ", Garantia: " + garantia;
    }
}