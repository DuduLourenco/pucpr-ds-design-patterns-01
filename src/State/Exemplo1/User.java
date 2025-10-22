package State.Exemplo1;

public class User {
    private String name, email;
    private UserState state;

    public boolean ban() {
        return state.ban(this);
    }

    public boolean unban() {
        return state.unban(this);
    }
}
