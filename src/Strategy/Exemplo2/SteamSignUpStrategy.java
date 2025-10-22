package Strategy.Exemplo2;

public class SteamSignUpStrategy implements UserSignUpStrategy {
    @Override
    public boolean signup() {
        System.out.println("Realizando login com a conta Microsoft.");
        return true;
    }
}
