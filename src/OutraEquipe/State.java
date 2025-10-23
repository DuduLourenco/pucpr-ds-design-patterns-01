package OutraEquipe;

interface AtividadeState {
  boolean makeDone();
  boolean makeUndone();
}

class AtividadeDoneState implements AtividadeState {
  private Atividade atividade;

  public AtividadeDoneState(Atividade atividade) {
    this.atividade = atividade;
  }

  @Override
  public boolean makeDone() {
    System.out.println("A atividade já está concluída.");
    return false;
  }

  @Override
  public boolean makeUndone() {
    atividade.setState(new AtividadeUndoneState(atividade));
    System.out.println("A atividade foi marcada como não concluída.");
    return true;
  }
}

class AtividadeUndoneState implements AtividadeState {
  private Atividade atividade;

  public AtividadeUndoneState(Atividade atividade) {
    this.atividade = atividade;
  }

  @Override
  public boolean makeDone() {
    atividade.setState(new AtividadeDoneState(atividade));
    System.out.println("A atividade foi marcada como concluída.");
    return true;
  }

  @Override
  public boolean makeUndone() {
    System.out.println("A atividade já está não concluída.");
    return false;
  }
}

class Atividade {
  private String descricao, data;
  private AtividadeState state;

  public Atividade(String descricao, String data) {
    this.descricao = descricao;
    this.data = data;
    this.state = new AtividadeUndoneState(this);
  }

  public AtividadeState getState() {
    return state;
  }

  public void setState(AtividadeState state) {
    this.state = state;
  }

  public String getDescricao() {
    return descricao;
  }

  public String getData() {
    return data;
  }

  public boolean makeDone() {
    return state.makeDone();
  }

  public boolean makeUndone() {
    return state.makeUndone();
  }
}

public class State {
  public static void main(String[] args) {
    Atividade atividade = new Atividade("Estudar Design Patterns", "2023-10-10");
    atividade.makeDone();
    atividade.makeUndone();
  }
}
