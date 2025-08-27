package notificacao;

public class Email implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("enviando notificação via email com a mensagem: " + mensagem);
    }
}
