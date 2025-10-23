package FactoryMethod.Exemplo1;

public class MobileGameFactory extends GameFactory {
    @Override
    public Game createGame() {
        return new MobileGame();
    }
}
