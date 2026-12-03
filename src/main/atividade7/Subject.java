public interface Subject {
    void adicionarObserver(Observer observer);
    void removerObserver(Observer observer);
    void notificarDisponibilidade();
    void notificarPromocao();
}
