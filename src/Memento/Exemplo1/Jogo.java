package Memento.Exemplo1;

import java.util.Date;

public class Jogo {
    private final int id;
    private String nome, resumo;
    private Date lancamento;

    public Jogo(int id, String nome, String resumo, Date lancamento) {
        this.id = id;
        this.nome = nome;
        this.resumo = resumo;
        this.lancamento = lancamento;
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

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    public Date getLancamento() {
        return lancamento;
    }

    public void setLancamento(Date lancamento) {
        this.lancamento = lancamento;
    }
}
