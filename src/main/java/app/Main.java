package app;

import data.ClienteDAO;
import data.FacturaDAO;
import data.ProductoDAO;
import model.Cliente;
import model.DetalleFactura;
import model.Factura;
import model.Producto;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ClienteDAO clienteDAO = new ClienteDAO();
        ProductoDAO productoDAO = new ProductoDAO();
        FacturaDAO facturaDAO = new FacturaDAO();

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE VENTAS =====");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Registrar producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Crear factura");
            System.out.println("6. Listar facturas");
            System.out.println("7. Listar detalle de facturas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> {
                    System.out.print("Identificación: ");
                    String identificacion = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Correo: ");
                    String correo = sc.nextLine();

                    Cliente cliente = new Cliente(identificacion, nombre, apellido, correo);
                    clienteDAO.insertar(cliente);
                }

                case 2 -> clienteDAO.listar();

                case 3 -> {
                    System.out.print("Código: ");
                    String codigo = sc.nextLine();
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = Double.parseDouble(sc.nextLine());
                    System.out.print("Stock: ");
                    int stock = Integer.parseInt(sc.nextLine());

                    Producto producto = new Producto(codigo, nombre, precio, stock);
                    productoDAO.insertar(producto);
                }

                case 4 -> productoDAO.listar();

                case 5 -> {
                    System.out.print("ID del cliente: ");
                    int idCliente = Integer.parseInt(sc.nextLine());

                    Factura factura = new Factura(idCliente);

                    String continuar;
                    do {
                        System.out.print("ID del producto: ");
                        int idProducto = Integer.parseInt(sc.nextLine());

                        System.out.print("Cantidad: ");
                        int cantidad = Integer.parseInt(sc.nextLine());

                        double precio = productoDAO.obtenerPrecioPorId(idProducto);

                        if (precio > 0) {
                            factura.agregarDetalle(new DetalleFactura(idProducto, cantidad, precio));
                        } else {
                            System.out.println("Producto no encontrado.");
                        }

                        System.out.print("¿Desea agregar otro producto? (s/n): ");
                        continuar = sc.nextLine();

                    } while (continuar.equalsIgnoreCase("s"));

                    facturaDAO.crearFactura(factura);
                }

                case 6 -> facturaDAO.listarFacturas();

                case 7 -> facturaDAO.listarDetalleFactura();

                case 0 -> System.out.println("Aplicación finalizada.");

                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
}   