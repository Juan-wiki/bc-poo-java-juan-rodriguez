public class Dispositivo {
    private String modelo;
    private String tipo;
    private String serial;


    public Dispositivo(String modelo, String tipo, String serial) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.serial = serial;
    }


    public String getModelo() {
        return modelo;
    }


    public void setModelo(String modelo) {
        this.modelo = modelo;
    }


    public String getTipo() {
        return tipo;
    }


    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


    public String getSerial() {
        return serial;
    }


    public void setSerial(String serial) {
        this.serial = serial;
    }


    public void mostrarDispositivo() {
        System.out.println("Dispositivo: " + modelo + " | Tipo: " + tipo + " | SN: " + serial);
    }
}