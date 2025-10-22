package State.Exemplo1;

public class UserInactiveState implements UserState {
    @Override
    public boolean ban(User user) {
        System.out.println("O usuário já está BANIDO/INATIVO");
        return false;
    }

    @Override
    public boolean unban(User user) {
        return true;
    }
}
