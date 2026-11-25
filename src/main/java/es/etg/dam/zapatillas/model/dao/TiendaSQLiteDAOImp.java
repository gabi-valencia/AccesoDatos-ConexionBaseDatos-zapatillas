package es.etg.dam.zapatillas.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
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
        String crearTablaSql = "CREATE TABLE IF NOT EXISTS zapatilla (codigo integer PRIMARY KEY, nombre text, marca text, precio real, stock integer, tienda text)";
        // Llamamos a nuestro metodo y guardamos lo que nos devuelva:
        Connection conn = connect();
        PreparedStatement st = conn.prepareStatement(crearTablaSql); // --> Sentencia
        st.execute();
        // Cerramos la conexion:
        st.close();
        conn.close();
    }

    // Inserta una zapatilla en la tabla usamos ? como huecos y los rellenamos
    // con los datos de la zapatilla. Devuelve el número de filas insertadas.

    @Override
    public int insertar(Zapatilla a) throws SQLException {
        String insertarSql = "INSERT INTO zapatilla VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = connect();
        PreparedStatement st = conn.prepareStatement(insertarSql);
        // Deberemos de rellenar los huecos del insert con los datos de la zapatilla:
        st.setInt(1, a.getCodigo());
        st.setString(2, a.getNombre());
        st.setString(3, a.getMarca());
        st.setFloat(4, a.getPrecio());
        st.setInt(5, convertirStock(a.isStock())); // --> Llamamos a nuestro metodo
        st.setString(6, a.getTienda());

        // Guardamos lo que nos devuelve el ejecutable
        int ejecutar = st.executeUpdate();
        st.close(); // --> cerramos
        conn.close(); // --> cerramos
        return ejecutar;
    }

    // Actualiza el precio y el stock de la zapatilla con ese código.
    // Devuelve cuántas filas se han cambiado (0 si el código no existe).
    @Override
    public int actualizar(Zapatilla a) throws SQLException {
        String actualizarSQL = "UPDATE zapatilla SET precio = ?, stock = ? WHERE codigo = ?";
        Connection conn = connect();
        PreparedStatement st = conn.prepareStatement(actualizarSQL);
        st.setFloat(1, a.getPrecio());
        st.setInt(2, convertirStock(a.isStock()));
        st.setInt(3, a.getCodigo());
        // --------------------------------------------------------//
        int actualizar = st.executeUpdate();
        st.close(); // --> cerramos
        conn.close(); // --> cerramos
        return actualizar;
    }

    @Override
    public List<Zapatilla> listaZapatillas() throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listaZapatillas'");
    }

    @Override
    public List<Zapatilla> listaZapatillas(String nombre) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listaZapatillas'");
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
