
/**
 *18/09/25
 * @author Andy Lopez
 */ 
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controlador ctrl = new Controlador();
        int op;
        do {
            System.out.println("\n--- Ferretería El Tejar ---");
            System.out.println("1. Listar productos");
            System.out.println("2. Crear producto");
            System.out.println("3. Actualizar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1:
                    ctrl.listar().forEach(p -> System.out.println(p.descripcion()));
                    break;
                case 2:
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Precio: "); double precio = sc.nextDouble();
                    System.out.print("Cantidad: "); int cantidad = sc.nextInt(); sc.nextLine();

                    System.out.print("Tipo (1=Herramienta, 2=Material, otro=Genérico): ");
                    int tipo = sc.nextInt(); sc.nextLine();

                    if (tipo == 1) {
                        System.out.print("Marca: "); String marca = sc.nextLine();
                        ctrl.crear(new Herramienta(id, nombre, precio, cantidad, marca));
                    } else if (tipo == 2) {
                        System.out.print("Tipo de material: "); String t = sc.nextLine();
                        ctrl.crear(new Material(id, nombre, precio, cantidad, t));
                    } else {
                        ctrl.crear(new Producto(id, nombre, precio, cantidad));
                    }
                    break;
                case 3:
                    System.out.print("ID a actualizar: "); String idA = sc.nextLine();
                    System.out.print("Nuevo precio: "); double p = sc.nextDouble();
                    System.out.print("Nueva cantidad: "); int c = sc.nextInt(); sc.nextLine();
                    ctrl.actualizar(idA, p, c);
                    break;
                case 4:
                    System.out.print("ID a eliminar: "); String idE = sc.nextLine();
                    ctrl.eliminar(idE);
                    break;
            }
        } while (op != 5);
    }
}