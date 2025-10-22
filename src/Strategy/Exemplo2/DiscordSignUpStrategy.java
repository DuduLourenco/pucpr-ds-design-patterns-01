package Strategy.Exemplo2;

public class DiscordSignUpStrategy implements UserSignUpStrategy {
    @Override
    public boolean signup() {
        System.out.println("Realizando login com a conta Meta (Facebbok ou Instagram).");
        return true;
    }
}
