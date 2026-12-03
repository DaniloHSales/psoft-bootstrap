public class AgenteLogisticaObserver implements Observer {
    @Override
    public void produtoDisponivel(Produto produto) {
        System.out.println("\n[AGENTE DE LOGISTICA]");
        System.out.println("Produto disponivel: " + produto.getNome());
        System.out.println("Calculando a melhor opcao de entrega para diferentes regioes...");
    }

    @Override
    public void produtoEmPromocao(Produto produto) {
        // Este agente nao precisa agir quando ha uma promocao.
    }
}
