package org.example;
//Patrón de Comportamiento: State
interface EstadoATM { void insertarTarjeta(); void retirarDinero(); }

class SinTarjeta implements EstadoATM {
    public void insertarTarjeta() { System.out.println("Tarjeta aceptada. Bienvenido"); }
    public void retirarDinero() { System.out.println("Error: Inserte tarjeta primero"); }
}

class ConTarjeta implements EstadoATM {
    public void insertarTarjeta() { System.out.println("Error: Ya hay una tarjeta"); }
    public void retirarDinero() { System.out.println("Dinero entregado. Retire su tarjeta"); }
}

// Contexto
class Cajero {
    private EstadoATM estadoActual = new SinTarjeta();
    public void setEstado(EstadoATM e) { this.estadoActual = e; }
    public void meterTarjeta() { estadoActual.insertarTarjeta(); }
    public void sacarPlata() { estadoActual.retirarDinero(); }
}

public class Ejercicio3 {
    public static void main(String[] args) {
        Cajero atm = new Cajero();
        atm.sacarPlata(); // Intento fallido

        atm.setEstado(new ConTarjeta()); // Cambio de estado
        atm.sacarPlata();
        atm.meterTarjeta();
    }
}