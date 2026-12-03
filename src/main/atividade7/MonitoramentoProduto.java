import java.util.ArrayList;
import java.util.List;

public class MonitoramentoProduto implements Subject {
    private final Produto produto;
    private final List<Observer> observers = new ArrayList<>();

    public MonitoramentoProduto(Produto produto) {
        this.produto = produto;
    }

    @Override
    public void adicionarObserver(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarDisponibilidade() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.produtoDisponivel(produto);
        }
    }

    @Override
    public void notificarPromocao() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.produtoEmPromocao(produto);
        }
    }

    public void atualizarDisponibilidade(boolean disponivel) {
        if (disponivel && !produto.isDisponivel()) {
            produto.setDisponivel(true);
            notificarDisponibilidade();
        } else if (!disponivel) {
            produto.setDisponivel(false);
        }
    }

    public void atualizarPromocao(String codigoPromocional) {
        if (!produto.isEmPromocao()) {
            produto.setPromocao(true, codigoPromocional);
            notificarPromocao();
        }
    }

    public void encerrarPromocao() {
        produto.setPromocao(false, null);
    }
}
