package notificacao;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while(true) {
            System.out.println("digite a opção (push, sms, email):");
            String opcao = scan.nextLine();
            ServicoNotificacao servico;

            if (opcao.equals("push")) {
                servico = new ServicoNotificacaoPush();
                servico.notificar("teste push");
            }
            if (opcao.equals("email")) {
                servico = new ServicoNotificacaoEmail();
                servico.notificar("teste email");
            }
            if (opcao.equals("sms")) {
                servico = new ServicoNotificacaoSMS();
                servico.notificar("teste SMS");
            }
        }
    }
}
