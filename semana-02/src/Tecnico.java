public class Tecnico {
    private String nombre;
    private String especialidad;
    private String idTecnico;


    public Tecnico(String nombre, String especialidad, String idTecnico) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.idTecnico = idTecnico;
    }


    public void mostrarTecnico() {
        System.out.println("Técnico: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("ID Técnico: " + idTecnico);
        System.out.println("----------------------");
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getEspecialidad() {
        return especialidad;
    }


    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }


    public String getIdTecnico() {
        return idTecnico;
    }


    public void setIdTecnico(String idTecnico) {
        this.idTecnico = idTecnico;
    }
}

