package es.etg.dam.zapatillas.model.dao;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import es.etg.dam.zapatillas.model.Zapatilla;

public class TiendaSQLiteDAOImp implements TiendaDAO {
    // Nombre del fichero de la base de datos (está en resources, en el mismo
    // paquete)
    private static final String DATABASE_NAME = "zapatillas.db";
    // URL de JDBC; el %s se cambia por la ruta del fichero
    private static final String JDBC_URL = "jdbc:sqlite:%s";

    // Busca el fichero .db y abre la conexión con él
    public Connection connect() throws Exception {
        URL resource = TiendaSQLiteDAOImp.class.getResource(DATABASE_NAME); // Nombre de la base de datos
        String path = new File(resource.toURI()).getAbsolutePath();
        String url = String.format(JDBC_URL, path);
        Connection conn = DriverManager.getConnection(url);
        return conn;
    }

    @Override
    public void crearTablaZapatillas() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crearTablaZapatillas'");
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
