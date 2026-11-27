package es.etg.dam.zapatillas.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.etg.dam.zapatillas.model.Zapatilla;

public class TiendaMariaDBDAOImp implements TiendaDAO {
    // Datos de conexión a MariaDB.
    // EN CLASE: servidor del instituto (192.168.3.1) con usuario dam / dam_pw
    // EN CASA: MariaDB de mi PC (localhost) con usuario libro_ad / libro_ad
    // Para cambiar, comentar un bloque y descomentar el otro.
    private static final String BASEDATOS = "libro_ad";
    private static final String PORT = "3306";

    // --- Clase ---
    private static final String HOST = "192.168.3.1";
    private static final String USER = "dam";
    private static final String PASS = "dam_pw";

    // --- Casa ---
    // private static final String HOST = "localhost";
    // private static final String USER = "libro_ad";
    // private static final String PASS = "libro_ad";

    // La URL se monta con los datos de arriba
    private static final String URL = "jdbc:mariadb://" + HOST + ":" + PORT + "/" + BASEDATOS;

    // A diferencia de SQLite, MariaDB es un servidor: necesita usuario y contraseña
    public Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Crea la tabla zapatilla si todavía no existe
    @Override
    public void crearTablaZapatillas() throws Exception {
        // Creamos la consulta que cree la tabla:
        String crearTablaSql = """
                CREATE TABLE IF NOT EXISTS zapatilla(
                 codigo INT PRIMARY KEY,
                 nombre VARCHAR(45),
                  marca VARCHAR(45),
                  precio FLOAT, stock BOOLEAN,
                  tienda VARCHAR(45))""";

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
            // En MariaDB el stock es BOOLEAN, así que usamos setBoolean directamente.
            // en SQLite hacía falta convertirStock() porque allí no existe el tipo boolean
            st.setBoolean(5, a.isStock());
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
            st.setBoolean(2, a.isStock());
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
        // En MariaDB no hace falta COLLATE NOCASE: ya compara sin importar mayúsculas
        String listaSql = "SELECT codigo, nombre, marca, precio, stock, tienda FROM zapatilla WHERE nombre = ?";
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

}
