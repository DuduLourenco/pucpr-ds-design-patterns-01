package Memento.Exemplo1;

import java.util.Stack;

public class HistoricoJogoBiblioteca {
    private Stack<JogoBibliotecaMemento> historico;

    public HistoricoJogoBiblioteca() {
        historico = new Stack<>();
    }

    public void salvarEstado(JogoBibliotecaMemento memento) {
        historico.push(memento);
    }

    public JogoBibliotecaMemento desfazer() {
        if(!historico.isEmpty()) {
            return historico.pop();
        }

        return null;
    }
}
