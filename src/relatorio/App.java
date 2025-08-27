package relatorio;

public class App {
    public static void main(String[] args) {

        // Exemplo de seleção dinâmica por argumento
        GeradorRelatorio escolhida = escolherLogisticaPorArg(args);
        escolhida.processarRelatorio("teste");
    }

    private static GeradorRelatorio escolherLogisticaPorArg(String[] args) {
        if (args != null && args.length > 0) {
            String modo = args[0].toLowerCase();
            if (modo.startsWith("pdf")) return new GeradorRelatorioPDF();
            if (modo.startsWith("excel")) return new GeradorRelatorioExcel();
            if (modo.startsWith("html")) return new GeradorRelatorioHTML();

        }
        return new GeradorRelatorioPDF(); // padrão
    }
}
