package FactoryMethod.Exemplo1;

public class ConsoleGameFactory extends GameFactory {
    @Override
    public Game createGame() {
        return new ConsoleGame();
    }
}
