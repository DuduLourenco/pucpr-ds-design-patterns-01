package Strategy.Exemplo1;

public class Authenticator {
    private AuthStrategy authStrategy;

    public Authenticator(AuthStrategy authStrategy) {
        this.authStrategy = authStrategy;
    }

    public boolean login() {
        return this.authStrategy.login();
    }

    public void setAuthStrategy(AuthStrategy authStrategy) {
        this.authStrategy = authStrategy;
    }
}
