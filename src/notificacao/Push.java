package notificacao;

public class Push implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("enviando notificação via push com a mensagem: " + mensagem);
    }
}
