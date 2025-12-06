package com.tecnofix;

import com.tecnofix.Dominio.Cliente;
import com.tecnofix.Dominio.Dispositivo;
import com.tecnofix.Dominio.RepairOrder;

public class Main {
    public static void main(String[] args) {

        RepairOrder rep1 = new RepairOrder("REP-001", "Juan Torres", "Técnico Andrés", "Cambio de pantalla", "05/12/2025", "10:00 AM");
        RepairOrder rep2 = new RepairOrder("REP-002", "Sofía Martínez", "Técnico Laura", "Revisión de batería", "06/12/2025", "02:30 PM");
        RepairOrder rep3 = new RepairOrder("REP-003", "Daniel Gómez", "Técnico Samuel", "Mantenimiento general", "07/12/2025", "11:15 AM");

        rep1.mostrarDetalles();
        rep2.mostrarDetalles();
        rep3.mostrarDetalles();

        Cliente cliente1 = new Cliente("Juan Torres", "1012345678", "3004567890", "juan.torres@gmail.com");
        Cliente cliente2 = new Cliente("Sofía Martínez", "99887766", "3209876543", "sofia.martinez@gmail.com");
        Cliente cliente3 = new Cliente("Daniel Gómez", "11223344", "3112233445", "daniel.gomez@gmail.com");

        cliente1.mostrarInfo();
        cliente2.mostrarInfo();
        cliente3.mostrarInfo();

        Dispositivo dis1 = new Dispositivo("Celular", "Samsung", "A32", "Pantalla rota", "En reparación");
        Dispositivo dis2 = new Dispositivo("Laptop", "HP", "Pavilion 15", "No enciende", "Revisado");
        Dispositivo dis3 = new Dispositivo("Tablet", "Lenovo", "Tab M10", "Falla en la batería", "Pendiente");

        dis1.mostrarInfo();
        dis2.mostrarInfo();
        dis3.mostrarInfo();
    }
}
