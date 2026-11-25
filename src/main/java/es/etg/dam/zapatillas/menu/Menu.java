package es.etg.dam.zapatillas.menu;

import java.util.List;

import javax.swing.JOptionPane;

import es.etg.dam.zapatillas.model.Zapatilla;
import es.etg.dam.zapatillas.model.dao.Modo;
import es.etg.dam.zapatillas.model.dao.TiendaDAO;
import es.etg.dam.zapatillas.model.dao.TiendaDAOFactory;

public class Menu {

    // Muestra el menú de conexiones y guarda la opción elegida por el usuario
    public void iniciarMenu() {
        Modo modo = null;
        int opcionMenu = -1;
        do {
            modo = null; // Volvemos a poner modo que valga null, para que asi no arrastra lo anterior en
                         // cada vuelta.
            String menu = JOptionPane.showInputDialog("Elige el tipo de conexión:\n" + //
                    "1) Mock\n" + //
                    "2) SQLite\n" + //
                    "3) MySQL\n" +
                    "0) Salir del menu");

            if (menu == null) {
                return;

            }
            try {
                opcionMenu = Integer.parseInt(menu);
                switch (opcionMenu) {

                    case 1 -> modo = Modo.MOCK;
                    case 2 -> modo = Modo.SQLITE;
                    case 3 -> modo = Modo.MYSQL;
                    case 0 -> JOptionPane.showMessageDialog(null, "Saliendo del menu...");
                    default -> JOptionPane.showMessageDialog(null, "Opcion no valida");
                }
                // Si ha elegido una conexión, pedimos a la factoría el DAO que toca
                if (modo != null) {
                    TiendaDAO dao = TiendaDAOFactory.obtenerDao(modo);
                    // Llamamos al segundo menu.
                    menuOperaciones(dao);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un numero valido");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al conectar con la base de datos: " + e.getMessage());

            }

        } while (opcionMenu != 0); // mientras la opcion sea distinto de 0, el menu se sigue ejecutando.

    }

    // Muestra el menu de operaciones y usa el DAO de la conexion que queramos
    // elegir

    public void menuOperaciones(TiendaDAO dao) {
        int elegirOpcion = -1;
        do {
            String menu = JOptionPane.showInputDialog(("¿Qué quieres hacer?\n" +
                    "1) Crear tabla\n" +
                    "2) Insertar\n" +
                    "3) Actualizar\n" +
                    "4) Listar todas\n" +
                    "5) Consultar por nombre\n" +
                    "0) Volver al menu anterior"));
            if (menu == null) {
                return;
                // Al estar dentro de un nuevo menu, con el return salimos de este metodo, pero
                // volvemos al menu 1, es decir, no se cierra el programa
            }
            try {
                elegirOpcion = Integer.parseInt(menu);
                switch (elegirOpcion) {
                    case 1 -> {
                        dao.crearTablaZapatillas();
                        JOptionPane.showMessageDialog(null, "Tabla creada correctamente");
                    }
                    case 2 -> {
                        int codigoZapatilla = Integer.parseInt(JOptionPane.showInputDialog("Código:"));
                        String nombreZapatilla = JOptionPane.showInputDialog("Nombre de la zapatilla:");
                        String marcaZapatilla = JOptionPane.showInputDialog("Marca:");
                        float precioZapatilla = Float
                                .parseFloat(JOptionPane.showInputDialog("Precio (usa punto, ej: 119.99):"));
                        boolean stockZapatilla = pedirStock(); // Llamamos al metodo

                        String tiendaZapatilla = JOptionPane.showInputDialog("Tienda:");
                        // Creamos el objeto Zapatilla con las 6 variables, creadas anteriormente.
                        Zapatilla zapatilla = new Zapatilla(codigoZapatilla, nombreZapatilla, marcaZapatilla,
                                precioZapatilla, stockZapatilla, tiendaZapatilla);
                        int filasInsertadas = dao.insertar(zapatilla);
                        JOptionPane.showMessageDialog(null, "Zapatillas insertadas: " + filasInsertadas);

                    }
                    case 3 -> {
                        int codigoZapatilla = Integer.parseInt(JOptionPane.showInputDialog("Código:"));
                        float precioZapatilla = Float
                                .parseFloat(JOptionPane.showInputDialog("Precio (usa punto, ej: 119.99):"));
                        boolean stockZapatilla = pedirStock();

                        // Creamos la zapatilla con el código a buscar y los datos nuevos; el resto no
                        // se usa
                        Zapatilla zapatilla = new Zapatilla(codigoZapatilla, null, null, precioZapatilla,
                                stockZapatilla, null);
                        int actualizarZapatilla = dao.actualizar(zapatilla);
                        JOptionPane.showMessageDialog(null,
                                "La cantidad de zapatillas actualizadas han sido: " + actualizarZapatilla);
                    }
                    case 4 -> {
                        // Listar las zapatillas y guardar lo que nos devuelve en una variable de tipo
                        // list
                        List<Zapatilla> zapatillas = dao.listaZapatillas();
                        String unirtexto = "";
                        for (Zapatilla z : zapatillas) {
                            unirtexto += z + "\n";
                        }
                        JOptionPane.showMessageDialog(null, "Listado de zapatillas:\n " + unirtexto);
                    }
                    case 5 -> {
                        String nombreZapatilla = JOptionPane.showInputDialog(null,
                                "Introduce el nombre de la zapatilla que quieres buscar");
                        List<Zapatilla> zapatillas = dao.listaZapatillas(nombreZapatilla);
                        String unirtexto = "";

                        // Vamos a verificar mediante un if, el cual compruebe que si la lista esta
                        // vacia, muestre el mensaje de error:
                        if (zapatillas.isEmpty()) {
                            JOptionPane.showMessageDialog(null,
                                    "La zapatilla que intentas buscar no ha sido encontrada");

                        } else {
                            for (Zapatilla z : zapatillas) {
                                unirtexto += z + "\n";
                            }
                            JOptionPane.showMessageDialog(null, "Zapatillas encontradas:\n " + unirtexto);
                        }

                    }
                    case 0 -> JOptionPane.showMessageDialog(null, "Volviendo al menu de conexion...");
                    default -> JOptionPane.showMessageDialog(null, "Opcion no valida");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un numero valido");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());

            }

        } while (elegirOpcion != 0);
    }

    // Pide al usuario si hay stock y lo convierte a true o false.
    // Solo acepta "si" o "no", sin importar mayúsculas (equalsIgnoreCase).
    // Ponemos "si".equalsIgnoreCase(respuesta) y no al revés porque, si el usuario
    // pulsa Cancelar, respuesta vale null y al revés daría error
    // Si escribe otra cosa pues lanza un error que recoge el catch del menú.

    private boolean pedirStock() {
        String respuesta = JOptionPane.showInputDialog("¿Hay stock? (si / no):");
        if ("si".equalsIgnoreCase(respuesta)) {
            return true;

        } else if ("no".equalsIgnoreCase(respuesta)) {
            return false;

        } else {
            throw new IllegalArgumentException("Tienes que escribir si o no");
        }
    }
}
