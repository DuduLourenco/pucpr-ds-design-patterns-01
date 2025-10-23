package FactoryMethod.Exemplo1;

public abstract class GameFactory {
    public abstract Game createGame();

    public void showInfos() {
        Game game = createGame();
        System.out.println("Mostrando informações do jogo:");
        System.out.println("Nome do Jogo: " + game.getName());
        System.out.println("Preço do Jogo: " + game.getPrice());
        System.out.println("Preço base da categoria: " + game.getBasePrice());
    }
}
