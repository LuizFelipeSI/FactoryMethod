package notificacao;

public abstract class ServicoNotificacao {
    // Factory Method
    protected abstract Notificacao criarNotificacao();
    // Lógica de negócio comum que usa o produto
    public void notificar(String mensagem) {
        Notificacao notificacao = criarNotificacao();
        notificacao.enviar(mensagem);
    }
}



