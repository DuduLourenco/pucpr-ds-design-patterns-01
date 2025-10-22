package Memento.Exemplo1;

public class EstadoJogoBiblioteca {
    private int id;
    private String nome;

    public EstadoJogoBiblioteca(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
