package org.example;
//Patrón de creacion: Abstract Factory
interface Email { void enviarCuerpo(); }
interface SMS { void enviarTexto(); }

class EmailUrgente implements Email {
    public void enviarCuerpo() { System.out.println("EMAIL [!] ALTA PRIORIDAD: Fallo en el servidor."); }
}
class SMSUrgente implements SMS {
    public void enviarTexto() { System.out.println("SMS [!] ALTA PRIORIDAD: Código de seguridad 1234."); }
}

class EmailInformativo implements Email {
    public void enviarCuerpo() { System.out.println("EMAIL: Tu resumen semanal está listo."); }
}
class SMSInformativo implements SMS {
    public void enviarTexto() { System.out.println("SMS: Tu pedido ha salido del depósito."); }
}

interface NotificacionFactory {
    Email crearEmail();
    SMS crearSMS();
}
class FabricaUrgente implements NotificacionFactory {
    public Email crearEmail() { return new EmailUrgente(); }
    public SMS crearSMS() { return new SMSUrgente(); }
}

class FabricaRegular implements NotificacionFactory {
    public Email crearEmail() { return new EmailInformativo(); }
    public SMS crearSMS() { return new SMSInformativo(); }
}

public class Ejercicio1 {
    public static void main(String[] args) {
        boolean esEmergencia = true;

        NotificacionFactory fabrica;

        if (esEmergencia) {
            fabrica = new FabricaUrgente();
        } else {
            fabrica = new FabricaRegular();
        }

        Email mail = fabrica.crearEmail();
        SMS sms = fabrica.crearSMS();

        mail.enviarCuerpo();
        sms.enviarTexto();
    }
}
