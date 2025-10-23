package OutraEquipe;

interface Atividade {
  String getDescricao();
  String getData();
  String getState();
}

class AtividadeOutdoor implements Atividade {
  @Override
  public String getDescricao() {
    return "Atividade ao ar livre";
  }

  @Override
  public String getData() {
    return "noite/dia";
  }

  @Override
  public String getState() {
    return "Outdoor";
  }
}

class AtividadeIndoor implements Atividade {
  @Override
  public String getDescricao() {
    return "Atividade interna";
  }

  @Override
  public String getData() {
    return "noite/dia";
  }

  @Override
  public String getState() {
    return "Indoor";
  }
}

abstract class AtividadeFactory {
  public abstract Atividade createAtividade();

  public void showInfos() {
    Atividade atividade = createAtividade();
    System.out.println("Mostrando informações da atividade:");
    System.out.println("Descrição: " + atividade.getDescricao());
    System.out.println("Data: " + atividade.getData());
    System.out.println("State: " + atividade.getState());
  }
}

class AtividadeOutdoorFactory extends AtividadeFactory {
  @Override
  public Atividade createAtividade() {
    return new AtividadeOutdoor();
  }
}

class AtividadeIndoorFactory extends AtividadeFactory {
  @Override
  public Atividade createAtividade() {
    return new AtividadeIndoor();
  }
}

public class FactoryMethod {
  public static void main(String[] args) {
    AtividadeOutdoorFactory aof = new AtividadeOutdoorFactory();
    aof.showInfos();

    AtividadeIndoorFactory aif = new AtividadeIndoorFactory();
    aif.showInfos();
  }
}
