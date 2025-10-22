package Memento.Exemplo2;

public class User {
    private int id;
    private String name, email;

    public User(String name, String email) {
        this.id = (int) (Math.random() * 100000);
        this.name = name;
        this.email = email;
    }

    public UserMemento save() {
        System.out.println("Saving user...");
        return new UserMemento(this.name, this.email);
    }

    public void restore(UserMemento memento) {
        System.out.println("Restoring user...");
        if(memento != null) {
            this.name = memento.getName();
            this.email = memento.getEmail();
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void showInfos() {
        System.out.println("----- USER -----");
        System.out.printf("ID: %s\n", this.id);
        System.out.printf("Name: %s\n", this.name);
        System.out.printf("E-mail: %s\n", this.email);
        System.out.println("----------------");
    }
}
