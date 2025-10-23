package FactoryMethod.Exemplo1;

public class MobileGame implements Game {
    @Override
    public String getName() {
        return "Jogo Mobile";
    }

    @Override
    public Double getPrice() {
        return 35.0;
    }

    @Override
    public Double getBasePrice() {
        return 30.0;
    }
}
