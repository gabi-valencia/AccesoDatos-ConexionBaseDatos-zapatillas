package es.etg.dam.zapatillas.menu;

import java.sql.SQLException;
import java.util.List;

import javax.swing.JOptionPane;

import es.etg.dam.zapatillas.model.Zapatilla;
import es.etg.dam.zapatillas.model.dao.Modo;
import es.etg.dam.zapatillas.model.dao.TiendaDAO;
import es.etg.dam.zapatillas.model.dao.TiendaDAOFactory;

public class Menu {
    private static final int MAX_CARACTERES = 45; // Se usa en el metodo pedir texto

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
                    "3) MySQL(MariaDB)\n" +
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
                        // Pedimos los datos; cada método comprueba que el dato sea válido
                        int codigoZapatilla = pedirCodigo();
                        String nombreZapatilla = pedirTexto("Nombre de la zapatilla:");
                        String marcaZapatilla = pedirTexto("Marca:");
                        float precioZapatilla = pedirPrecio();
                        boolean stockZapatilla = pedirStock();
                        String tiendaZapatilla = pedirTexto("Tienda:");

                        // Creamos el objeto Zapatilla con las 6 variables, creadas anteriormente.
                        Zapatilla zapatilla = new Zapatilla(codigoZapatilla, nombreZapatilla, marcaZapatilla,
                                precioZapatilla, stockZapatilla, tiendaZapatilla);
                        // Si la base de datos da error (tabla sin crear o código repetido),
                        // lo capturamos aquí para mostrar un mensaje entendible
                        try {
                            int filasInsertadas = dao.insertar(zapatilla);
                            JOptionPane.showMessageDialog(null, "Zapatillas insertadas: " + filasInsertadas);
                        } catch (SQLException e) {
                            JOptionPane.showMessageDialog(null, "No se ha podido insertar la zapatilla.\n"
                                    + "Comprueba que la tabla esté creada y que el código " + codigoZapatilla
                                    + " no exista ya.");
                        }
                    }
                    case 3 -> {
                        int codigoZapatilla = pedirCodigo();
                        float precioZapatilla = pedirPrecio();
                        boolean stockZapatilla = pedirStock();

                        // Creamos la zapatilla con el código a buscar y los datos nuevos; el resto no
                        // se usa
                        Zapatilla zapatilla = new Zapatilla(codigoZapatilla, null, null, precioZapatilla,
                                stockZapatilla, null);
                        int actualizarZapatilla = dao.actualizar(zapatilla);
                        // Si no se ha actualizado ninguna fila es porque no existe ninguna zapatilla
                        // con ese código
                        if (actualizarZapatilla == 0) {
                            JOptionPane.showMessageDialog(null,
                                    "El código que estás introduciendo no existe ni hace referencia a ninguna zapatilla");
                        } else {
                            JOptionPane.showMessageDialog(null, "Zapatilla actualizada correctamente");
                        }

                    }
                    case 4 -> {
                        // Listar las zapatillas y guardar lo que nos devuelve en una variable de tipo
                        // list
                        List<Zapatilla> zapatillas = dao.listaZapatillas();
                        String unirtexto = "";

                        // Si la tabla no tiene zapatillas, avisamos en vez de mostrar una lista en
                        // blanco
                        if (zapatillas.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No hay zapatillas guardadas");
                        } else {
                            for (Zapatilla z : zapatillas) {
                                unirtexto += z + "\n";
                            }
                            JOptionPane.showMessageDialog(null, "Listado de zapatillas:\n " + unirtexto);
                        }
                    }
                    case 5 -> {
                        String nombreZapatilla = pedirTexto("Introduce el nombre de la zapatilla que quieres buscar:");
                        List<Zapatilla> zapatillas = dao.listaZapatillas(nombreZapatilla);
                        String unirtexto = "";

                        // Vamos a verificar mediante un if, el cual compruebe que si la lista esta
                        // vacia, muestre el mensaje de error:
                        if (zapatillas.isEmpty()) {
                            JOptionPane.showMessageDialog(null,
                                    "La zapatilla '" + nombreZapatilla + "' no ha sido encontrada");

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

    // Pide si hay stock hasta que escriba "si" o "no" (sin importar mayúsculas).
    // Si escribe otra cosa, avisa y lo vuelve a pedir. Si pulsa Cancelar, cancela
    // la operación.

    private boolean pedirStock() {
        while (true) {
            String respuesta = JOptionPane.showInputDialog("¿Hay stock? (si / no):");
            // Si pulsa Cancelar, cancelamos la operación
            if (respuesta == null) {
                throw new IllegalArgumentException("Operación cancelada");
            }
            if ("si".equalsIgnoreCase(respuesta)) {
                return true;
            } else if ("no".equalsIgnoreCase(respuesta)) {
                return false;
            } else {
                // Respuesta no válida: avisamos y el bucle vuelve a preguntar
                JOptionPane.showMessageDialog(null, "Tienes que escribir si o no");
            }
        }
    }

    // Pide el código hasta que sea un número mayor que 0.
    // Si se equivoca, avisa y lo vuelve a pedir. Si pulsa Cancelar, cancela la
    // operación.
    private int pedirCodigo() {
        while (true) {
            String mensajeCodigo = JOptionPane.showInputDialog("Introduce el codigo de la zapatilla");
            if (mensajeCodigo == null) {
                throw new IllegalArgumentException("Operación cancelada");
            }
            try {
                int codigo = Integer.parseInt(mensajeCodigo);

                if (codigo <= 0) {
                    JOptionPane.showMessageDialog(null, "El código tiene que ser mayor que 0");
                } else {
                    return codigo;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Escribe un codigo valido");
            }

        }

    }

    // Pide el precio hasta que sea un número mayor que 0 (con punto decimal).
    // Si se equivoca, avisa y lo vuelve a pedir. Si pulsa Cancelar, cancela la
    // operación.
    private float pedirPrecio() {
        while (true) {
            String mensajePrecio = JOptionPane.showInputDialog("Introduce el precio (usa punto, ej: 119.99): ");
            // Si pulsa Cancelar, cancelamos la operación
            if (mensajePrecio == null) {
                throw new IllegalArgumentException("Operacion cancelada");
            }
            try {
                float precio = Float.parseFloat(mensajePrecio);
                // El precio no puede ser 0 ni negativo
                if (precio <= 0) {
                    JOptionPane.showMessageDialog(null, "El precio tiene que ser mayor que 0");
                } else {
                    return precio;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Escribe un precio valido");

            }

        }

    }

    // Pide un texto (nombre, marca o tienda) mostrando el mensaje que recibe.
    // Si lo deja vacío, con solo espacios o con más de MAX_CARACTERES letras,
    // avisa y lo vuelve a pedir. Si pulsa Cancelar, cancela la operación.
    private String pedirTexto(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            // Si pulsa Cancelar, cancelamos la operación
            if (texto == null) {
                throw new IllegalArgumentException("Operación cancelada");
            }
            // trim() quita los espacios del principio y del final antes de comprobar si
            // está vacío
            if (texto.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Este campo no puede estar vacío");
            } else if (texto.length() > MAX_CARACTERES) {
                JOptionPane.showMessageDialog(null,
                        "Solo se puede escribir un máximo de " + MAX_CARACTERES + " caracteres");
            } else {
                return texto;
            }
        }
    }
}