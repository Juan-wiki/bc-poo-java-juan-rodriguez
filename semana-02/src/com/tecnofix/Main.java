import com.tecnofix.GestorReparaciones;

public class Main {
    public static void main(String[] args) {


// Crear clientes
        Cliente c1 = new Cliente("Juan Martínez", "1032456789", "3205567812", "juan.martinez@correo.com");
        Cliente c2 = new Cliente("Sofía Ramírez", "1009876543", "3217788990", "sofia.ramirez@correo.com");


// Crear dispositivos
        Dispositivo d1 = new Dispositivo("Samsung Galaxy A52", "Celular", "SN-5522-A52");
        Dispositivo d2 = new Dispositivo("Lenovo IdeaPad 3", "Portátil", "SN-88-IP3");


// Crear técnicos
        Tecnico t1 = new Tecnico("Andrés Robles", "Celulares", "TEC-001");
        Tecnico t2 = new Tecnico("Daniela Torres", "Portátiles", "TEC-002");


// Crear repuestos
        repuesto r1 = new repuesto("Pantalla OLED", 280000, "REP-9001");
        repuesto r2 = new repuesto("Batería Samsung A52", 85000, "REP-5210");
        repuesto r3 = new repuesto("Pasta térmica", 15000, "REP-7777");


// Crear órdenes (versión completa)
        RepairOrder o1 = new RepairOrder(
                "ORD-001", c1, d1, "No enciende", t1, "En diagnóstico", 80000);


        o1.agregarRepuesto(r2);


        RepairOrder o2 = new RepairOrder(
                "ORD-002", c2, d2, "Sobrecalentamiento", t2, "En reparación", 150000);


        o2.agregarRepuesto(r3);


// Crear gestor
        GestorReparaciones gestor = new GestorReparaciones("TecnoFix");


        gestor.agregarOrden(o1);
        gestor.agregarOrden(o2);


// Mostrar todo
        gestor.mostrarTodas();
        System.out.println("Total de órdenes registradas: " + gestor.contarOrdenes());
    }
}