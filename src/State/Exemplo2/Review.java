package State.Exemplo2;

public class Review {
    private String title, description;
    private int Rate;
    private ReviewState state;

    public boolean makePublic() {
        return state.makePublic(this);
    }

    public boolean makePrivate() {
        return state.makePrivate(this);
    }
}
