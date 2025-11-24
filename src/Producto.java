public class Producto {
    private String nombre;
    private float precio;
    private int cantidad;
    private int id;

    public Producto(String nombre, float precio, int cantidad, int id) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }
    public void setExistencia(int existencia) {
        this.cantidad = cantidad;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Registro: " +"Nombre del Producto: " + nombre + ", Precio del Producto: " + precio + ", Cantidad: " + cantidad + ", ID: " + id;
    }
}
