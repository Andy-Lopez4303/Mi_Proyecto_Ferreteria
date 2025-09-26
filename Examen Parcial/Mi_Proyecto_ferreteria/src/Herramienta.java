
/**
 *18/09/25
 * @author Andy Lopez
 */ 

public class Herramienta extends Producto {
    private String marca;

    public Herramienta(String id, String nombre, double precio, int cantidad, String marca) {
        super(id, nombre, precio, cantidad);
        this.marca = marca;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    @Override
    public String descripcion() {
        return "Herramienta: " + getNombre() + " - Marca: " + marca + " - Q" + getPrecio() + " | Cantidad: " + getCantidad();
    }

    @Override
    public String toString() {
        return super.toString() + ";" + marca + ";Herramienta";
    }
}

