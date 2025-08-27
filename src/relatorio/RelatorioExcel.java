package relatorio;

public class RelatorioExcel implements Relatorio {
    public void gerar(String conteudo) {
        System.out.println("gerando relatório em Excel com conteúdo:");
        System.out.println(conteudo);
    }
}
