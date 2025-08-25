package com.ferreteria.controlador;

import com.ferreteria.dao.ProductoDAO;
import com.ferreteria.dao.UsuarioDAO;
import com.ferreteria.modelo.Producto;
import com.ferreteria.modelo.Usuario;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductoDAO productoDao = new ProductoDAO();
        UsuarioDAO usuarioDao = new UsuarioDAO();
        int opcion = 0; // ⚡ Inicialización obligatoria

        do {
            System.out.println("\n==== Menú Principal ====");
            System.out.println("1. Gestión de Productos");
            System.out.println("2. Gestión de Usuarios");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.nextLine();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    gestionProductos(sc, productoDao);
                    break;
                case 2:
                    gestionUsuarios(sc, usuarioDao);
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 3);

        sc.close();
    }

    // ===== Gestión de Productos =====
    public static void gestionProductos(Scanner sc, ProductoDAO dao) {
        int opcion = 0; // ⚡ Inicialización obligatoria
        do {
            System.out.println("\n---- Gestión de Productos ----");
            System.out.println("1. Insertar Producto");
            System.out.println("2. Listar Productos");
            System.out.println("3. Actualizar Producto");
            System.out.println("4. Eliminar Producto");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.nextLine();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    double precio;
                    do {
                        System.out.print("Precio: ");
                        while (!sc.hasNextDouble()) {
                            System.out.println("Ingrese un número válido.");
                            sc.next();
                        }
                        precio = sc.nextDouble();
                    } while (precio <= 0);

                    int stock;
                    do {
                        System.out.print("Stock: ");
                        while (!sc.hasNextInt()) {
                            System.out.println("Ingrese un número válido.");
                            sc.next();
                        }
                        stock = sc.nextInt();
                    } while (stock < 0);
                    sc.nextLine();

                    dao.insertarProducto(new Producto(0, nombre, precio, stock));
                    System.out.println("Producto insertado correctamente.");
                    break;

                case 2:
                    List<Producto> productos = dao.listarProductos();
                    if (productos.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        System.out.println("ID | Nombre | Precio | Stock");
                        for (Producto p : productos) {
                            System.out.println(
                                    p.getId() + " | " + p.getNombre() + " | " + p.getPrecio() + " | " + p.getStock());
                        }
                    }
                    break;

                case 3:
                    System.out.print("ID del producto a actualizar: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Ingrese un número válido.");
                        sc.next();
                    }
                    int idActualizar = sc.nextInt();
                    sc.nextLine();
                    if (dao.existeProducto(idActualizar)) {
                        System.out.print("Nuevo nombre: ");
                        String nNombre = sc.nextLine();

                        double nPrecio;
                        do {
                            System.out.print("Nuevo precio: ");
                            while (!sc.hasNextDouble()) {
                                System.out.println("Ingrese un número válido.");
                                sc.next();
                            }
                            nPrecio = sc.nextDouble();
                        } while (nPrecio <= 0);

                        int nStock;
                        do {
                            System.out.print("Nuevo stock: ");
                            while (!sc.hasNextInt()) {
                                System.out.println("Ingrese un número válido.");
                                sc.next();
                            }
                            nStock = sc.nextInt();
                        } while (nStock < 0);
                        sc.nextLine();

                        dao.actualizarProducto(new Producto(idActualizar, nNombre, nPrecio, nStock));
                        System.out.println("Producto actualizado correctamente.");
                    } else {
                        System.out.println("El producto con ID " + idActualizar + " no existe.");
                    }
                    break;

                case 4:
                    System.out.print("ID del producto a eliminar: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Ingrese un número válido.");
                        sc.next();
                    }
                    int idEliminar = sc.nextInt();
                    sc.nextLine();
                    if (dao.existeProducto(idEliminar)) {
                        System.out.print("¿Está seguro de eliminar este producto? (S/N): ");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("S")) {
                            dao.eliminarProducto(idEliminar);
                            System.out.println("Producto eliminado correctamente.");
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }
                    } else {
                        System.out.println("El producto con ID " + idEliminar + " no existe.");
                    }
                    break;

                case 5:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }

    // ===== Gestión de Usuarios =====
    public static void gestionUsuarios(Scanner sc, UsuarioDAO dao) {
        int opcion = 0; // ⚡ Inicialización obligatoria
        do {
            System.out.println("\n---- Gestión de Usuarios ----");
            System.out.println("1. Insertar Usuario");
            System.out.println("2. Listar Usuarios");
            System.out.println("3. Actualizar Usuario");
            System.out.println("4. Eliminar Usuario");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.nextLine();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Correo: ");
                    String correo = sc.nextLine();
                    System.out.print("Contraseña: ");
                    String pass = sc.nextLine();
                    dao.insertarUsuario(new Usuario(0, nombre, correo, pass));
                    System.out.println("Usuario insertado correctamente.");
                    break;

                case 2:
                    List<Usuario> usuarios = dao.listarUsuarios();
                    if (usuarios.isEmpty()) {
                        System.out.println("No hay usuarios registrados.");
                    } else {
                        System.out.println("ID | Nombre | Correo | Contraseña");
                        for (Usuario u : usuarios) {
                            System.out.println(u.getId() + " | " + u.getNombre() + " | " + u.getCorreo() + " | "
                                    + u.getPassword());
                        }
                    }
                    break;

                case 3:
                    System.out.print("ID del usuario a actualizar: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Ingrese un número válido.");
                        sc.next();
                    }
                    int idAct = sc.nextInt();
                    sc.nextLine();
                    if (dao.existeUsuario(idAct)) {
                        System.out.print("Nuevo nombre: ");
                        String nNom = sc.nextLine();
                        System.out.print("Nuevo correo: ");
                        String nCorreo = sc.nextLine();
                        System.out.print("Nueva contraseña: ");
                        String nPass = sc.nextLine();
                        dao.actualizarUsuario(new Usuario(idAct, nNom, nCorreo, nPass));
                        System.out.println("Usuario actualizado correctamente.");
                    } else {
                        System.out.println("El usuario con ID " + idAct + " no existe.");
                    }
                    break;

                case 4:
                    System.out.print("ID del usuario a eliminar: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Ingrese un número válido.");
                        sc.next();
                    }
                    int idDel = sc.nextInt();
                    sc.nextLine();
                    if (dao.existeUsuario(idDel)) {
                        System.out.print("¿Está seguro de eliminar este usuario? (S/N): ");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("S")) {
                            dao.eliminarUsuario(idDel);
                            System.out.println("Usuario eliminado correctamente.");
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }
                    } else {
                        System.out.println("El usuario con ID " + idDel + " no existe.");
                    }
                    break;

                case 5:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }
}