package es.etg.dam.zapatillas;

import java.sql.Connection;

import es.etg.dam.zapatillas.model.dao.TiendaSQLiteDAOImp;

public class Main {
    public static void main(String[] args) {
        try {
            TiendaSQLiteDAOImp dao = new TiendaSQLiteDAOImp();
            Connection conn = dao.connect();
            System.out.println("Conexión con SQLite correcta");
            conn.close();
        } catch (Exception e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
    }
}