import java.util.ArrayList;
import java.text.NumberFormat;
import java.util.Locale;


public class RepairOrder {
    private String codigo;
    private Cliente cliente;
    private Dispositivo dispositivo;
    private String descripcion; // problema descrito por el cliente
    private Tecnico tecnico;
    private String estado; // Ej: "En diagnóstico", "En reparación", "Finalizada"
    private double costoEstimado;
    private ArrayList<repuesto> repuestos;


    public RepairOrder(String codigo, Cliente cliente, Dispositivo dispositivo, String descripcion,
                       Tecnico tecnico, String estado, double costoEstimado) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.dispositivo = dispositivo;
        this.descripcion = descripcion;
        this.tecnico = tecnico;
        this.estado = estado;
        this.costoEstimado = costoEstimado;
        this.repuestos = new ArrayList<>();
    }


    public void agregarRepuesto(repuesto r) {
        if (r != null) {
            repuestos.add(r);
        }
    }


    public double calcularCostoRepuestos() {
        double total = 0;
        for (repuesto r : repuestos) {
            total += r.getPrecio();
        }
        return total;
    }


    public double calcularCostoTotal() {
        return costoEstimado + calcularCostoRepuestos();
    }


    public void mostrarDetalles() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        System.out.println("=================================");
        System.out.println("Orden: " + codigo);
        cliente.mostrarCliente();
        dispositivo.mostrarDispositivo();
        System.out.println("Descripción del problema: " + descripcion);
        System.out.println("Técnico asignado: " + tecnico.getNombre() + " (" + tecnico.getEspecialidad() + ")");
        System.out.println("Estado: " + estado);
        System.out.println("Costo estimado: " + nf.format(costoEstimado));


        if (!repuestos.isEmpty()) {
            System.out.println("Repuestos:");
            for (repuesto r : repuestos) {
                System.out.println(" - " + r.obtenerDescripcion());
            }
            System.out.println("Costo repuestos: " + nf.format(calcularCostoRepuestos()));
        } else {