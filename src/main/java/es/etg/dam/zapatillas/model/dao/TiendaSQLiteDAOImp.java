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

    @Override
    public void crearTablaZapatillas() throws Exception {
        // Creamos la consulta que cree la tabla:
        String consultaSql = "CREATE TABLE IF NOT EXISTS zapatilla (codigo integer PRIMARY KEY, nombre text, marca text, precio real, stock integer, tienda text)";
        //Llamamos a nuestro metodo y guardamos lo que nos devuelva:
        Connection conn = connect();
        PreparedStatement st = conn.prepareStatement(consultaSql); // --> Sentencia
        st.execute();
        //Cerramos la conexion:
        st.close();
        conn.close();
    }

    @Override
    public int insertar(Zapatilla a) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insertar'");
    }

    @Override
    public int actualizar(Zapatilla a) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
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
}
