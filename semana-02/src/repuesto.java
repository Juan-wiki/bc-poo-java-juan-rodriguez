import java.text.NumberFormat;
import java.util.Locale;



public class repuesto {
    private String nombre;
    private double precio;
    private String codigo;


    public repuesto(String nombre, double precio, String codigo) {
        this.nombre = nombre;
        this.precio = precio;
        this.codigo = codigo;
    }


    public String obtenerDescripcion() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("en", "CO"));
        return nombre + " - " + nf.format(precio) + " (Código: " + codigo + ")";
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public double getPrecio() {
        return precio;
    }


    public void setPrecio(double precio) {
        this.precio = precio;
    }


    public String getCodigo() {
        return codigo;
    }


    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}