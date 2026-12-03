public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto(
                "Notebook Dell",
                "https://www.loja.com/notebook-dell"
        );

        MonitoramentoProduto monitoramento = new MonitoramentoProduto(produto);

        UsuarioObserver usuario = new UsuarioObserver("Danilo");
        AgenteLogisticaObserver logistica = new AgenteLogisticaObserver();
        AgenteRecomendacaoObserver recomendacao = new AgenteRecomendacaoObserver();

        monitoramento.adicionarObserver(usuario);
        monitoramento.adicionarObserver(logistica);
        monitoramento.adicionarObserver(recomendacao);

        System.out.println("=== SISTEMA DE MONITORAMENTO ===");

        System.out.println("\n=== PRODUTO DISPONIVEL ===");
        monitoramento.atualizarDisponibilidade(true);

        System.out.println("\n=== PRODUTO EM PROMOCAO ===");
        monitoramento.atualizarPromocao("DESCONTO20");
    }
}
