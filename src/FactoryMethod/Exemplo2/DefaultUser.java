package FactoryMethod.Exemplo2;

public class DefaultUser implements User {
    private String name, email, password;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getEmail() {
        return this.email;
    }

    @Override
    public String getPassword() {
        return this.password;
    }
}
