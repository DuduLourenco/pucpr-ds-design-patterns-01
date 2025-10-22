package Strategy.Exemplo2;

public class CredentialsSignUpStrategy implements UserSignUpStrategy {
    @Override
    public boolean signup() {
        System.out.println("Realizando login com credenciais.");
        return true;
    }
}
