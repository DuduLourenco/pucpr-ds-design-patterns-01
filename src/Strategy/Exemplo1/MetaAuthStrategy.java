package Strategy.Exemplo1;

public class MetaAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Realizando login com a conta Meta (Facebbok ou Instagram).");
        return true;
    }
}
