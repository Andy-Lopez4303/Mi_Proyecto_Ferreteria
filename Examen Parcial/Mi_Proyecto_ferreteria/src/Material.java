
/**
 *18/09/25
 * @author Andy Lopez
 */ 

public class Material extends Producto {
    private String tipo;

    public Material(String id, String nombre, double precio, int cantidad, String tipo) {
        super(id, nombre, precio, cantidad);
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    @Override
    public String descripcion() {
        return "Material: " + getNombre() + " - Tipo: " + tipo + " - Q" + getPrecio() + " | Cantidad: " + getCantidad();
    }

    @Override
    public String toString() {
        return super.toString() + ";" + tipo + ";Material";
    }
}

