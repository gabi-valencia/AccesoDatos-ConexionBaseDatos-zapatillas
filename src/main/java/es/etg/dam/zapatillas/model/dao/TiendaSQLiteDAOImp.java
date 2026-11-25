package es.etg.dam.zapatillas.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.etg.dam.zapatillas.model.Zapatilla;

public class TiendaSQLiteDAOImp implements TiendaDAO {
    // Ruta del fichero de la base de datos, desde la carpeta raíz del proyecto
    private static final String RUTA_BD = "src/main/resources/es/etg/dam/zapatillas/model/dao/zapatillas.db";
    // URL de conexión de JDBC para SQLite
    private static final String URL = "jdbc:sqlite:" + RUTA_BD;

    // Abre la conexión con la base de datos
    public Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Crea la tabla zapatilla si todavía no existe
    @Override
    public void crearTablaZapatillas() throws Exception {
        // Creamos la consulta que cree la tabla:
        String crearTablaSql = """
                CREATE TABLE IF NOT EXISTS zapatilla(
                 codigo integer PRIMARY KEY,
                 nombre text,
                  marca text,
                  precio real, stock integer,
                  tienda text);
                  """;
        // Abrimos la conexión; el try la cierra sola al terminar.
        try (Connection conn = connect();
                PreparedStatement st = conn.prepareStatement(crearTablaSql)) {
            st.execute(); // -->Ejecutamos la Sentencia
        }

    }

    // Inserta una zapatilla en la tabla usamos ? como huecos y los rellenamos
    // con los datos de la zapatilla. Devuelve el número de filas insertadas.

    @Override
    public int insertar(Zapatilla a) throws SQLException {
        String insertarSql = "INSERT INTO zapatilla VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = connect();
                PreparedStatement st = conn.prepareStatement(insertarSql)) {
            // Deberemos de rellenar los huecos del insert con los datos de la zapatilla:
            st.setInt(1, a.getCodigo());
            st.setString(2, a.getNombre());
            st.setString(3, a.getMarca());
            st.setFloat(4, a.getPrecio());
            st.setInt(5, convertirStock(a.isStock())); // --> Llamamos a nuestro metodo
            st.setString(6, a.getTienda());
            return st.executeUpdate();
        }

    }

    // Actualiza el precio y el stock de la zapatilla con ese código.
    // Devuelve cuántas filas se han cambiado (0 si el código no existe).
    @Override
    public int actualizar(Zapatilla a) throws SQLException {
        String actualizarSQL = "UPDATE zapatilla SET precio = ?, stock = ? WHERE codigo = ?";

        try (Connection conn = connect();
                PreparedStatement st = conn.prepareStatement(actualizarSQL)) {
            st.setFloat(1, a.getPrecio());
            st.setInt(2, convertirStock(a.isStock()));
            st.setInt(3, a.getCodigo());
            return st.executeUpdate();
        }

    }

    // Devuelve todas las zapatillas de la tabla
    @Override
    public List<Zapatilla> listaZapatillas() throws SQLException {
        // SELECT con los campos que queremos sacar de la tabla
        String listaSql = "SELECT codigo, nombre, marca, precio, stock, tienda FROM zapatilla";
        // Lista vacía donde iremos guardando las zapatillas que leamos
        List<Zapatilla> zapatillas = new ArrayList<>();

        // El ResultSet guarda las filas que devuelve el SELECT.
        // Usamos executeQuery() porque el SELECT solo lee datos, no los cambia.
        try (Connection conn = connect();
                PreparedStatement st = conn.prepareStatement(listaSql);
                ResultSet rs = st.executeQuery()) {

            // rs.next() pasa a la siguiente fila; cuando no quedan, el bucle para
            while (rs.next()) {
                // Leemos cada columna de la fila por su nombre
                int codigo = rs.getInt("codigo");
                String nombre = rs.getString("nombre");
                String marca = rs.getString("marca");
                float precio = rs.getFloat("precio");
                // El stock está guardado como 1 o 0; getBoolean lee el 1 como true
                boolean stock = rs.getBoolean("stock");
                String tienda = rs.getString("tienda");

                // Creamos la zapatilla y la guardamos en la lista
                Zapatilla zapatilla = new Zapatilla(codigo, nombre, marca, precio, stock, tienda);
                zapatillas.add(zapatilla);

            }
        }
        // Devolvemos todas las zapatillas leídas
        return zapatillas;
    }

    // Devuelve las zapatillas que tengan el nombre buscado.
    // Es casi igual que listaZapatillas(), pero con un WHERE para filtrar por
    // nombre.
    @Override
    public List<Zapatilla> listaZapatillas(String nombre) throws SQLException {
        // SELECT con un WHERE: el ? se rellena con el nombre que busca el usuario.
        // COLLATE NOCASE hace que no importen las mayúsculas
        String listaSql = "SELECT codigo, nombre, marca, precio, stock, tienda FROM zapatilla WHERE nombre = ? COLLATE NOCASE";
        // Lista vacía donde iremos guardando las zapatillas que leamos
        List<Zapatilla> zapatillas = new ArrayList<>();

        try (Connection conn = connect();
                PreparedStatement st = conn.prepareStatement(listaSql)) {
            // Rellenamos el hueco con el nombre buscado
            st.setString(1, nombre);

            // Usamos un segundo try porque la consulta tiene que ejecutarse
            // después de rellenar el hueco, no antes
            try (ResultSet rs = st.executeQuery()) {
                // rs.next() pasa a la siguiente fila; cuando no quedan, el bucle para
                while (rs.next()) {
                    // Leemos cada columna de la fila por su nombre
                    int codigo = rs.getInt("codigo");
                    String buscaZapatilla = rs.getString("nombre");
                    String marca = rs.getString("marca");
                    float precio = rs.getFloat("precio");
                    // El stock está guardado como 1 o 0; getBoolean lee el 1 como true
                    boolean stock = rs.getBoolean("stock");
                    String tienda = rs.getString("tienda");

                    // Creamos la zapatilla y la guardamos en la lista
                    Zapatilla zapatilla = new Zapatilla(codigo, buscaZapatilla, marca, precio, stock, tienda);
                    zapatillas.add(zapatilla);
                }
            }
        }
        // Devolvemos las zapatillas encontradas
        return zapatillas;
    }

    // Boolean --> explicacion: SQLite no tiene tipo boolean: guardamos 1 si hay
    // stock y 0 si no, cuando vemos lo que insertamos en nuestra base de datos DB
    // Bowser, el apartado filtro saldra con un 0 si no hay stock, de si haberlo
    // saldrá un 1
    private int convertirStock(boolean stock) {
        if (stock) {
            return 1;

        } else {
            return 0;
        }

    }
}
