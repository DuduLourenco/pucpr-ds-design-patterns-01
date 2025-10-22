package State.Exemplo2;

public class ReviewPublicState implements ReviewState {
    @Override
    public boolean makePublic(Review review) {
        return true;
    }

    @Override
    public boolean makePrivate(Review review) {
        System.out.println("A review já está PÚBLICA");
        return false;
    }
}
