package relatorio;

public abstract class GeradorRelatorio {
    // Factory Method
    protected abstract Relatorio criarRelatorio();
    // Lógica de negócio comum que usa o produto
    public void processarRelatorio(String conteudo) {
        Relatorio relatorio = criarRelatorio();
        relatorio.gerar(conteudo);
    }
}



