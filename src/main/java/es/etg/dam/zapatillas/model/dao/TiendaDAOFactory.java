package es.etg.dam.zapatillas.model.dao;

public class TiendaDAOFactory {
    // Devuelve el DAO que toca según el tipo de conexión elegido en el menú
    public static TiendaDAO obtenerDao(Modo modo) throws Exception {
        if (modo == Modo.SQLITE) {
            return new TiendaSQLiteDAOImp();
        } else {
            return new TiendaMockDAOImp();
        }
    }
}
