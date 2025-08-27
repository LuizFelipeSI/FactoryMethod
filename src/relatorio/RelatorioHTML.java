package relatorio;

public class RelatorioHTML implements Relatorio {
    public void gerar(String conteudo) {
        System.out.println("gerando relatório em HTML com conteúdo:");
        System.out.println("<html><body>" + conteudo + "</body></html>");
    }
}
