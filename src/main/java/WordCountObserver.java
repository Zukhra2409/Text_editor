public class WordCountListener implements EditorListener {
    @Override
    public void update(String eventType, String message) {
        if ("TEXT_EDITED".equals(eventType)) {
            String[] words = message.split("\\s+");
            int wordCount = 0;
            if (message.trim().length() > 0) {
                wordCount = words.length;
            }
            System.out.println("Текст обновлен. Всего слов: " + wordCount);
        }
    }
}