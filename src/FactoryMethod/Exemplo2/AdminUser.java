package FactoryMethod.Exemplo2;

public class AdminUser implements User {
    private String name, email, password;

    @Override
    public String getName() {
        return "ADMIN " + this.name;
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
