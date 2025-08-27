package relatorio;

public class RelatorioPDF implements Relatorio {
    public void gerar(String conteudo) {
        System.out.println("gerando relatório em PDF com conteúdo:");
        System.out.println(conteudo);
    }
}
