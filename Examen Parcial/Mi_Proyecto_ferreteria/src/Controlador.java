
/**
 *18/09/25
 * @author Andy Lopez
 */ 
import java.util.*;

public class Controlador {
    private List<Producto> productos;

    public Controlador() {
        productos = ArchivoUtil.cargar();
    }

    public void crear(Producto p) {
        productos.add(p);
        ArchivoUtil.guardar(productos);
    }

    public List<Producto> listar() {
        return productos;
    }

    public Producto buscar(String id) {
        for (Producto p : productos)
            if (p.getId().equals(id)) return p;
        return null;
    }

    public void actualizar(String id, double precio, int cantidad) {
        Producto p = buscar(id);
        if (p != null) {
            p.setPrecio(precio);
            p.setCantidad(cantidad);
            ArchivoUtil.guardar(productos);
        }
    }

    public void eliminar(String id) {
        productos.removeIf(p -> p.getId().equals(id));
        ArchivoUtil.guardar(productos);
    }
}