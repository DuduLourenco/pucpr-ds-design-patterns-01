package OutraEquipe;

import java.util.Stack;

class User {
    private int id;
    private String name, email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public UserMemento save() {
        return new UserMemento(this.name, this.email);
    }

    public void restore(UserMemento memento) {
        this.setName(memento.getName());
        this.setEmail(memento.getEmail());
    }
}

class UserMemento {
    private String name, email;

    public UserMemento(String name, String email) {
        this.name = name;
        this.email = email;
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
}

class UserHistory {
    private Stack<UserMemento> history;

    public UserHistory() {
        this.history = new Stack<>();
    }

    public void save(UserMemento memento) {
        history.push(memento);
    }

    public UserMemento undo() {
        return this.history.pop();
    }
}

public class Memento {
    public static void main(String[] args) {
        User user = new User(1, "Eduardo", "eduardo@email.com");

        UserHistory history = new UserHistory();
        history.save(user.save());

        user.setEmail("novoemail@email.com");
        System.out.println(user.getEmail());

        user.restore(history.undo());
        System.out.println(user.getEmail());
    }
}
