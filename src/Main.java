import Notificadores.*;

public class Main {
    public static void main(String[] args) {
        new UsuarioService(new EmailNotificador()).registrar("Paulo");
        new UsuarioService(new SmsNotificador()).registrar("Julia");
        new UsuarioService(new WhatsappNotificador()).registrar("Antônio");
    }
}
