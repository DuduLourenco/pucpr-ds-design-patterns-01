package Strategy.Exemplo1;

public class MicrosoftAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Realizando login com a conta Microsoft.");
        return true;
    }
}
