public class AgenteRecomendacaoObserver implements Observer {
    @Override
    public void produtoDisponivel(Produto produto) {
        // Este agente nao precisa agir quando ha disponibilidade.
    }

    @Override
    public void produtoEmPromocao(Produto produto) {
        System.out.println("\n[AGENTE DE RECOMENDACAO]");
        System.out.println("Produto em promocao: " + produto.getNome());
        System.out.println("Atualizando produtos recomendados por categoria...");
    }
}
