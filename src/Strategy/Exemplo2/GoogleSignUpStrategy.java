package Strategy.Exemplo2;

public class GoogleSignUpStrategy implements UserSignUpStrategy {
    @Override
    public boolean signup() {
        System.out.println("Realizando login com a conta Google.");
        return true;
    }
}
