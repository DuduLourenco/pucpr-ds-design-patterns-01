package OutraEquipe;

interface AuthStrategy {
    boolean login();
}

class Authenticator  {
    private AuthStrategy authStrategy;

    public Authenticator(AuthStrategy authStrategy) {
        this.authStrategy = authStrategy;
    }

    public AuthStrategy getAuthStrategy() {
        return authStrategy;
    }

    public void setAuthStrategy(AuthStrategy authStrategy) {
        this.authStrategy = authStrategy;
    }

    public boolean login() {
        return authStrategy.login();
    }
}

class MetaAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Utilizando MetaAuthStrategy...");
        return true;
    }
}

class MicrosoftAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Utilizando MicrosoftAuthStrategy...");
        return true;
    }
}

class GoogleAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Utilizando GoogleAuthStrategy...");
        return true;
    }
}

class CredentialsAuthStrategy implements AuthStrategy {
    @Override
    public boolean login() {
        System.out.println("Utilizando CredentialsAuthStrategy...");
        return true;
    }
}

public class Strategy {
    public static void main(String[] args) {
        MetaAuthStrategy metaStrategy = new MetaAuthStrategy();
        MicrosoftAuthStrategy microsoftStrategy = new MicrosoftAuthStrategy();
        GoogleAuthStrategy googleStrategy = new GoogleAuthStrategy();
        CredentialsAuthStrategy credentialsStrategy = new CredentialsAuthStrategy();

        Authenticator auth = new Authenticator(metaStrategy);
        auth.login();

        auth.setAuthStrategy(microsoftStrategy);
        auth.login();

        auth.setAuthStrategy(googleStrategy);
        auth.login();

        auth.setAuthStrategy(credentialsStrategy);
        auth.login();
    }
}
