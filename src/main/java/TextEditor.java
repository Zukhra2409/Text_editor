import java.util.ArrayList;
import java.util.List;

public class TextEditor {
    private String textContent = "";
    private TextFormatStrategy currentStrategy;
    private final List<EditorEventObserver> observers = new ArrayList<>();
    private final HistoryManager historyManager = HistoryManager.getInstance();

    public TextEditor(TextFormatStrategy initialStrategy) {
        this.currentStrategy = initialStrategy;
    }

    public TextMemento createMemento() {
        return new TextMemento(textContent);
    }

    private void restoreFromMemento(TextMemento memento) {
        if (memento != null) {
            this.textContent = memento.getState();
            notifyObservers("undo", this.textContent);
        }
    }

    public void undo() {
        TextMemento prev = historyManager.undo();
        if (prev != null) {
            restoreFromMemento(prev);
        }
    }

    public void registerObserver(EditorEventObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    private void notifyObservers(String eventType, String message) {
        for (EditorEventObserver o : observers) {
            o.update(eventType, message);
        }
    }

    public void editText(String newText) {
        historyManager.saveState(createMemento());
        this.textContent = newText;
        notifyObservers("text_changed", newText);
    }

    public void setFormatStrategy(TextFormatStrategy newStrategy) {
        if (newStrategy != null) {
            this.currentStrategy = newStrategy;
            notifyObservers("format_changed", newStrategy.getName());
        }
    }

    public String getFormattedText() {
        if (currentStrategy == null) {
            return textContent;
        }
        return currentStrategy.format(textContent);
    }

    public String getCurrentText() {
        return this.textContent;
    }

    public TextFormatStrategy getCurrentStrategy() {
        return this.currentStrategy;
    }

    public void saveDocument() {
        notifyObservers("saved", textContent);
    }
}