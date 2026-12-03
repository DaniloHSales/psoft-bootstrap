public class UsuarioObserver implements Observer {
    private final String nome;

    public UsuarioObserver(String nome) {
        this.nome = nome;
    }

    @Override
    public void produtoDisponivel(Produto produto) {
        System.out.println("\n[NOTIFICACAO AO USUARIO]");
        System.out.println("Ola, " + nome + "!");
        System.out.println("O produto " + produto.getNome() + " esta disponivel!");
        System.out.println("Link: " + produto.getLink());
    }

    @Override
    public void produtoEmPromocao(Produto produto) {
        System.out.println("\n[NOTIFICACAO AO USUARIO]");
        System.out.println("O produto " + produto.getNome() + " entrou em promocao!");
        System.out.println("Link: " + produto.getLink());
        System.out.println("Cupom: " + produto.getCodigoPromocional());
    }
}
