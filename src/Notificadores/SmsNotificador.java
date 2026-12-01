package Notificadores;

public class SmsNotificador implements Notificador {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando por SMS: " + mensagem);
    }
}
