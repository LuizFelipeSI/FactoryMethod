package notificacao;

public class ServicoNotificacaoSMS extends ServicoNotificacao {
    @Override
    protected Notificacao criarNotificacao() {
        return new SMS();
    }
}

