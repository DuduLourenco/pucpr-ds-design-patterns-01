package State.Exemplo2;

public class ReviewPrivateState implements ReviewState {
    @Override
    public boolean makePublic(Review review) {
        System.out.println("A review já está PRIVADA.");
        return false;
    }

    @Override
    public boolean makePrivate(Review review) {
        return true;
    }
}
