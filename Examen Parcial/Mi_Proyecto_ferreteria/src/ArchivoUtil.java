
/**
 *18/09/25
 * @author Andy Lopez
 */ 
import java.io.*;
import java.util.*;

public class ArchivoUtil {
    private static final String FILE_NAME = "datos.txt";

    public static void guardar(List<Producto> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Producto p : lista) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static List<Producto> cargar() {
        List<Producto> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(";");
                if (d.length >= 5) {
                    String tipo = d[4];
                    if ("Herramienta".equalsIgnoreCase(tipo)) {
                        lista.add(new Herramienta(d[0], d[1], Double.parseDouble(d[2]),
                                Integer.parseInt(d[3]), d[4]));
                    } else if ("Material".equalsIgnoreCase(tipo)) {
                        lista.add(new Material(d[0], d[1], Double.parseDouble(d[2]),
                                Integer.parseInt(d[3]), d[4]));
                    } else {
                        lista.add(new Producto(d[0], d[1], Double.parseDouble(d[2]), Integer.parseInt(d[3])));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Archivo no encontrado, se creará nuevo.");
        }
        return lista;
    }
}
