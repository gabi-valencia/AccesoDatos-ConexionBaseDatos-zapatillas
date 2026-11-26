package es.etg.dam.zapatillas.model.dao;

public class TiendaDAOFactory {
    // Devuelve el DAO que toca según el tipo de conexión elegido en el menú
    public static TiendaDAO obtenerDao(Modo modo) throws Exception {
        if (modo == Modo.SQLITE) {
            return new TiendaSQLiteDAOImp();
        } else if (modo == Modo.MYSQL) {
            return new TiendaMariaDBDAOImp();
        } else {
            return new TiendaMockDAOImp();
        }
    }
}
