package relatorio;

public class GeradorRelatorioPDF extends GeradorRelatorio {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioPDF();
    }
}

