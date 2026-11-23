package es.etg.dam.zapatillas.menu;

import javax.swing.JOptionPane;

import es.etg.dam.zapatillas.model.dao.Modo;

public class Menu {

    // Muestra el menú de conexiones y guarda la opción elegida por el usuario
    public void iniciarMenu() {
        Modo modo = null;
        int opcionMenu = -1;
        do {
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
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Introduce un numero valido");
            }

        } while (opcionMenu != 0); // mientras la opcion sea distinto de 0, el menu se sigue ejecutando.

    }
}
