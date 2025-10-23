package FactoryMethod.Exemplo2;

public class AdminUserFactory extends UserFactory {
    @Override
    public User createUser() {
        return new AdminUser();
    }
}
