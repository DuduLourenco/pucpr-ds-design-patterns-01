package Strategy.Exemplo1;

public class CredentialsAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Realizando login com credenciais.");
        return true;
    }
}
