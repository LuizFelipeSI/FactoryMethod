package relatorio;

public class GeradorRelatorioExcel extends GeradorRelatorio {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioExcel();
    }
}

