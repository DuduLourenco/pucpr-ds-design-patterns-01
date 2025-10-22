package Strategy.Exemplo2;

public class UserSIgnUp {
    private UserSignUpStrategy userSignUpStrategy;

    public UserSIgnUp(UserSignUpStrategy userSignUpStrategy) {
        this.userSignUpStrategy = userSignUpStrategy;
    }

    public boolean login() {
        return this.userSignUpStrategy.signup();
    }

    public void setAuthStrategy(UserSignUpStrategy userSignUpStrategy) {
        this.userSignUpStrategy = userSignUpStrategy;
    }
}
