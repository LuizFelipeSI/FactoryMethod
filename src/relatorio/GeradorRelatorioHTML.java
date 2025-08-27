package relatorio;

public class GeradorRelatorioHTML extends GeradorRelatorio {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioHTML();
    }
}

