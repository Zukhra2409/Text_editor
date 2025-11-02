import java.util.Stack;

public class HistoryManager {
    private static HistoryManager instance;
    private final Stack<TextMemento> history = new Stack<>();

    private HistoryManager() {
    }

    public static HistoryManager getInstance() {
        if (instance == null) {
            instance = new HistoryManager();
        }
        return instance;
    }

    public void saveState(TextMemento memento) {
        history.push(memento);
        System.out.println("Документ сохранен для отмены.");
    }

    public TextMemento undo() {
        if (!history.isEmpty()) {
            System.out.println("Восстановление предыдущего состояния.");
            return history.pop();
        }
        System.out.println("Невозможно отменить: история пуста.");
        return null;
    }
}