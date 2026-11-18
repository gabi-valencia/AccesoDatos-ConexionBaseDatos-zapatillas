package es.etg.dam.zapatillas.model.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.etg.dam.zapatillas.model.Zapatilla;

public class TiendaMockDAOImp implements TiendaDAO {
    // Mock: no crea ninguna tabla, solo es de prueba
    @Override
    public void crearTablaZapatillas() throws Exception {

    }

    // Devolvemos un 1, ya que el mock finge que se ha insertado bien
    @Override
    public int insertar(Zapatilla a) throws SQLException {
        return 1;
    }

    @Override
    public int actualizar(Zapatilla a) throws SQLException {
        return 1;
    }

    // Devuelve una lista con dos zapatillas inventadas
    @Override
    public List<Zapatilla> listaZapatillas() throws SQLException {
        List<Zapatilla> zapatillas = new ArrayList<>();
        zapatillas.add(new Zapatilla(1, "test1", "test1", 0.01F, true, "test1"));
        zapatillas.add(new Zapatilla(2, "test2", "test2", 0.02F, false, "test2"));

        return zapatillas;
    }

    // Devuelve una zapatilla inventada con el nombre que se ha buscado
    @Override
    public List<Zapatilla> listaZapatillas(String nombre) throws SQLException {
        List<Zapatilla> zapatillas = new ArrayList<>();
        zapatillas.add(new Zapatilla(1, nombre, "test1", 0.01F, true, "test1"));
        return zapatillas;

    }

}