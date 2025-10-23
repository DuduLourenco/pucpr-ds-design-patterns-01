package FactoryMethod.Exemplo2;

public class DefaultUserFactory extends UserFactory {
    @Override
    public User createUser() {
        return new DefaultUser();
    }
}
