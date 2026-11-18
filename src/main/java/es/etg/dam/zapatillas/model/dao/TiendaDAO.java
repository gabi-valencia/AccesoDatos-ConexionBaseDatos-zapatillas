package es.etg.dam.zapatillas.model.dao;

import java.sql.SQLException;
import java.util.List;

import es.etg.dam.zapatillas.model.Zapatilla;

public interface TiendaDAO {

    // Crea la tabla de zapatillas en la base de datos
    public void crearTablaZapatillas() throws Exception;

    // Insertar los datos en la base de datos:
    public int insertar(Zapatilla a) throws SQLException;

    // Actualizar los datos:
    public int actualizar(Zapatilla a) throws SQLException;

    // Listar todos los datos:
    public List<Zapatilla> listaZapatillas() throws SQLException;

    // Consulta las zapatillas que tengan el nombre indicado
    public List<Zapatilla> listaZapatillas(String nombre) throws SQLException;
}
