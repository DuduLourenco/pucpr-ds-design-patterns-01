package FactoryMethod.Exemplo1;

public class ConsoleGame implements Game {

    @Override
    public String getName() {
        return "Jogo de Console";
    }

    @Override
    public Double getPrice() {
        return 70.0;
    }

    @Override
    public Double getBasePrice() {
        return 70.0;
    }
}
