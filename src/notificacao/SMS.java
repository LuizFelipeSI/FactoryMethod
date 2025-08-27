package notificacao;

public class SMS implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("enviando notificação via SMS com a mensagem: " + mensagem);
    }
}
