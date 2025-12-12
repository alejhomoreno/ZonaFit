package zona_fit.presentacion;

import zona_fit.datos.ClienteDAO;
import zona_fit.datos.IClienteDAO;
import zona_fit.dominio.Cliente;

import java.util.Scanner;

public class ZonaFitApp {
    public static void main(String[] args) {
        zonaFitApp();
    }

    private static void zonaFitApp() {
        var salir = false;
        var consola = new Scanner(System.in);
        IClienteDAO clienteDao = new ClienteDAO();
        while (!salir) {
            try {
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpciones(consola, opcion, clienteDao);
            } catch (Exception e) {
                System.out.println("Error al ejecutar opciones: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static int mostrarMenu(Scanner consola) {
        System.out.print("""
                (Autor: Alejandro moreno..!)
                *** zona fit ***
                1. Listar clientes
                2. Buscar clientes
                3. Agregar clientes
                4. Modificar clientes
                5. Eliminar cliente
                6. salir
                Elige una opcion:\s""");
        return Integer.parseInt(consola.nextLine());
    }

    private static boolean ejecutarOpciones(Scanner consola, int opcion, IClienteDAO clienteDAO) {
        var salir = false;
        switch (opcion) {
            case 1 -> {
                System.out.println("----- Listado de Clientes -----");
                var cliente1 = clienteDAO.listarClientes();
                cliente1.forEach(System.out::println);
            }
            case 2 -> {
                System.out.print("Indroduce el Id del Cliente a buscar: ");
                var idcliente = Integer.parseInt(consola.nextLine());
                var cliente = new Cliente(idcliente);
                var encontrado = clienteDAO.buscarClientesPorId(cliente);
                if (encontrado)
                    System.out.println("Cliente encontrado: " + cliente);
                else
                    System.out.println("Cliente no encotrado: " + cliente);

            }

            case 3 -> {
                System.out.println("--- Agregar cliente ---");
                System.out.print("Nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Apellido: ");
                var apellido = consola.nextLine();
                System.out.print("Membresia: ");
                var membresia = Integer.parseInt(consola.nextLine());
                var cliente = new Cliente(nombre, apellido, membresia);
                var agregado = clienteDAO.agregarCliente(cliente);
                if (agregado)
                    System.out.println("Cliente agregado: " + cliente);
                else
                    System.out.println("Cliente no agregado: " + cliente);

            }

            case 4 -> {
                System.out.println("--- modificar cliente ---");
                System.out.print("Id cliente: ");
                var idcliente = Integer.parseInt(consola.nextLine());
                System.out.print("Nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Apellido: ");
                var apellido = consola.nextLine();
                System.out.print("Membresia: ");
                var membresia = Integer.parseInt(consola.nextLine());
                var cliente = new Cliente(idcliente, nombre, apellido, membresia);
                var modificar = clienteDAO.modificarCliente(cliente);
                if (modificar)
                    System.out.println("Se modifico el cliente: " + cliente);
                else
                    System.out.println("No se modifico el cliente: " + cliente);
            }
            case 5 -> {
                System.out.println("---- Eliminar cliente ----");
                System.out.print("Id cliente: ");
                var idCliente = Integer.parseInt(consola.nextLine());
                var cliente = new Cliente(idCliente);
                var eliminado = clienteDAO.eliminarCliente(cliente);
                if (eliminado)
                    System.out.println("cliente eliminado: " + cliente);
                else
                    System.out.println("Cliente no eliminado: " + cliente);

            }
            case 6 -> {
                System.out.println("Haz pronto!");
                salir = true;
            }
            default -> System.out.println("Opcion no reconocida: " + opcion);
        }

        return salir;
    }
}
