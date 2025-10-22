package Memento.Exemplo2;

import java.util.Stack;

public class UserHistory {
    private Stack<UserMemento> history;

    public UserHistory() {
        history = new Stack<>();
    }

    public void save(UserMemento memento) {
      history.push(memento);
    }

    public UserMemento undo() {
        if(!history.isEmpty()) {
            return history.pop();
        }

        return null;
    }
}
