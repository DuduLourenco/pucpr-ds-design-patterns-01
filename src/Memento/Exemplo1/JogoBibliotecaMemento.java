package Memento.Exemplo1;

public class JogoBibliotecaMemento {
    private EstadoJogoBiblioteca estado;

    public JogoBibliotecaMemento(EstadoJogoBiblioteca estado) {
        this.estado = estado;
    }

    public EstadoJogoBiblioteca getEstado() {
        return estado;
    }

    public void setEstado(EstadoJogoBiblioteca estado) {
        this.estado = estado;
    }
}
