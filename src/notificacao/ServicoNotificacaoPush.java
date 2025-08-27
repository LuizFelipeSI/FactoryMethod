package notificacao;

public class ServicoNotificacaoPush extends ServicoNotificacao {
    @Override
    protected Notificacao criarNotificacao() {
        return new Push();
    }
}

