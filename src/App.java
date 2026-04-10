
import com.edu.ec.negocio.NotificadorEmail;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        NotificadorEmail notificador = new NotificadorEmail();
        notificador.enviar("ales", "chao");
    }
}
