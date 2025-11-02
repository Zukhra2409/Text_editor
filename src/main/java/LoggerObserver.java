public class LogListener implements EditorListener {
    @Override
    public void update(String eventType, String message) {
        String preview = message == null ? "" :
                message.substring(0, Math.min(message.length(), 40));
        System.out.println("Событие: " + eventType + " | Детали: " + preview + "...");
    }
}