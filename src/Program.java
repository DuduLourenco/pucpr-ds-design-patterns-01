import Memento.Exemplo2.User;
import Memento.Exemplo2.UserHistory;
import Strategy.Exemplo1.*;

public class Program {
    public static void strategy() {
        System.out.println("Starting strategy...");

        AuthStrategy credentialsStrategy = new CredentialsAuthStrategy();
        AuthStrategy metaStrategy = new MetaAuthStrategy();
        AuthStrategy microsoftStrategy = new MicrosoftAuthStrategy();
        AuthStrategy googleStrategy = new GoogleAuthStrategy();


        Authenticator auth = new Authenticator(credentialsStrategy);
        auth.login();

        auth.setAuthStrategy(metaStrategy);
        auth.login();

        auth.setAuthStrategy(microsoftStrategy);
        auth.login();

        auth.setAuthStrategy(googleStrategy);
        auth.login();
    }

    public static void memento() {
        System.out.println("Starting memento...");

        UserHistory history = new UserHistory();
        User user = new User("Eduardo Lourenço", "eduardo@email.com");
        user.showInfos();
        history.save(user.save());

        user.setEmail("eduardo+1@email.com");
        user.showInfos();

        user.setEmail("eduardo+2@gmail.com");
        user.setName("Eduardo Lourenço da Silva");
        user.showInfos();

        user.restore(history.undo());
        user.showInfos();
    }

    public static void main(String[] args) {
        strategy();
        System.out.println("\n\n");
        memento();
    }
}
