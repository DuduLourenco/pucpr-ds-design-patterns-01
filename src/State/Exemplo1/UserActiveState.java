package State.Exemplo1;

public class UserActiveState implements UserState {
    @Override
    public boolean ban(User user) {
        return true;
    }

    @Override
    public boolean unban(User user) {
        System.out.println("O usuário já está ATIVO");
        return false;
    }
}
