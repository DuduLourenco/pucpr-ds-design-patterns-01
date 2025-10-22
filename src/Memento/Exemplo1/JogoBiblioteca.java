package Memento.Exemplo1;

public class JogoBiblioteca {
    private int id;
    private Jogo jogo;
    private EstadoJogoBiblioteca estado;

    public JogoBiblioteca(int id, Jogo jogo, EstadoJogoBiblioteca estado) {
        this.id = id;
        this.jogo = jogo;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public Jogo getJogo() {
        return jogo;
    }

    public void setJogo(Jogo jogo) {
        this.jogo = jogo;
    }

    public EstadoJogoBiblioteca getEstado() {
        return estado;
    }

    public void setEstado(EstadoJogoBiblioteca estado) {
        System.out.printf("setEstado('%s')\n", estado.getNome());
        this.estado = estado;
    }

    public JogoBibliotecaMemento salvarEstado() {
        System.out.printf("Salvando estado '%s'\n", estado.getNome());
        return new JogoBibliotecaMemento(estado);
    }

    public void restaurarEstado(JogoBibliotecaMemento memento) {
        System.out.println("Restaurando estado...");
        if(memento != null) {
            this.estado = memento.getEstado();
        }
    }

    public void exibirEstado() {
        System.out.printf("Estado atual do jogo %s: %s\n", this.jogo.getNome(), this.estado.getNome());
    }
}
