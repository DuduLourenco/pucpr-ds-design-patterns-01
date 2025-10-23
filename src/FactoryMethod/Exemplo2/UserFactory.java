package FactoryMethod.Exemplo2;

public abstract class UserFactory {
    public abstract User createUser();

    public void showInfos() {
        User user = createUser();
        System.out.println("Mostrando informações do usuário:");
        System.out.println("Nome: " + user.getName());
        System.out.println("E-mail: " + user.getEmail());
        System.out.println("Senha: " + user.getPassword());
    }
}
