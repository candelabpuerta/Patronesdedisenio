package org.example;
// Patrón de Estructura: Bridge
interface Logistica { void entregar(); }
class CorreoArgentino implements Logistica {
    public void entregar() { System.out.println("Entregando por Correo Argentino"); }
}
class Andreani implements Logistica {
    public void entregar() { System.out.println("Entregando por Andreani"); }
}

// Abstracción
abstract class Pedido {
    protected Logistica logistica;
    public Pedido(Logistica l) { this.logistica = l; }
    abstract void procesar();
}

class PedidoExpress extends Pedido {
    public PedidoExpress(Logistica l) { super(l); }
    void procesar() { System.out.print("Procesando envío prioritario -> "); logistica.entregar(); }
}

public class Ejercicio2 {
    public static void main(String[] args) {
        Pedido miCompra = new PedidoExpress(new Andreani());
        miCompra.procesar();
    }
}