package Notificadores;

public class EmailNotificador implements Notificador {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando por Email: " + mensagem);
    }
}
