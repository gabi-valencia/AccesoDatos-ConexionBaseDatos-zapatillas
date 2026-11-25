package es.etg.dam.zapatillas.model;

public class Zapatilla {

    private int codigo;
    private String nombre;
    private String marca;
    private float precio;
    private boolean stock;
    private String tienda;

    // Constructor con todos los datos de la zapatilla
    public Zapatilla(int codigo, String nombre, String marca, float precio, boolean stock, String tienda) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.stock = stock;
        this.tienda = tienda;
    }

    // Getters para poder consultar cada dato desde fuera de la clase
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public float getPrecio() {
        return precio;
    }

    public boolean isStock() {
        return stock;
    }

    public String getTienda() {
        return tienda;
    }

    // Setters para poder cambiar los datos de la zapatilla (por ejemplo al
    // actualizar)
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public void setStock(boolean stock) {
        this.stock = stock;
    }

    public void setTienda(String tienda) {
        this.tienda = tienda;
    }

    // Para mostrar la zapatilla por pantalla de forma ordenada
    @Override
    // Mostramos el stock como "Si" o "No" en vez de true o false
    public String toString() {
        String textoStock;
        if (stock == true) {
            textoStock = "Si";

        } else {
            textoStock = "No";
        }
        return "Código: " + codigo
                + " | " + nombre
                + " | " + marca
                + " | " + precio + " euros"
                + " | En stock: " + textoStock
                + " | " + tienda;
    }
}
