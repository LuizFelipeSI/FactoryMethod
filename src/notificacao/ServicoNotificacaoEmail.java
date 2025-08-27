package notificacao;

public class ServicoNotificacaoEmail extends ServicoNotificacao {
    @Override
    protected Notificacao criarNotificacao() {
        return new Email();
    }
}

