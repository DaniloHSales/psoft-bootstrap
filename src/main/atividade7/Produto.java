public class Produto {
    private final String nome;
    private final String link;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;

    public Produto(String nome, String link) {
        this.nome = nome;
        this.link = link;
        this.disponivel = false;
        this.emPromocao = false;
    }

    public String getNome() {
        return nome;
    }

    public String getLink() {
        return link;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean isEmPromocao() {
        return emPromocao;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void setPromocao(boolean emPromocao, String codigoPromocional) {
        this.emPromocao = emPromocao;
        this.codigoPromocional = codigoPromocional;
    }
}
