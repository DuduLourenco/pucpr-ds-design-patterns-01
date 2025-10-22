package Strategy.Exemplo1;

public class GoogleAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Realizando login com a conta Google.");
        return true;
    }
}
