import java.util.Scanner;

public class EditorDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TextEditor editor = new TextEditor(new BoldStrategy());

        editor.registerObserver(new LoggerObserver());
        editor.registerObserver(new WordCountObserver());

        System.out.println("\n-------------------------");
        System.out.println("  ТЕКСТОВЫЙ РЕДАКТОР");
        System.out.println("-------------------------");

        boolean running = true;
        while (running) {
            System.out.println("\n- ВАШ ДОКУМЕНТ -");
            System.out.println("Текст: " + editor.getCurrentText());
            System.out.println("Формат: " + editor.getFormattedText());

            System.out.println("\nВыберите действие:");
            System.out.println("  1. Ввести/Заменить текст (EDIT)");
            System.out.println("  2. Изменить стратегию форматирования (FORMAT)");
            System.out.println("  3. Сохранить документ (SAVE)");
            System.out.println("  4. Отменить последнее действие (UNDO)");
            System.out.println("  5. Выход (EXIT)");
            System.out.print("Введите номер: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Введите новый текст: ");
                    String newText = scanner.nextLine();
                    editor.editText(newText);
                    break;
                case "2":
                    System.out.println("Выберите стратегию:");
                    System.out.println("    B - Жирный (" + new BoldStrategy().getName() + ")");
                    System.out.println("    I - Курсив (" + new ItalicStrategy().getName() + ")");
                    System.out.println("    U - Подчеркнутый (" + new UnderlineStrategy().getName() + ")");
                    System.out.print("Введите B, I или U: ");
                    String formatChoice = scanner.nextLine().trim().toUpperCase();

                    if (formatChoice.equals("B")) {
                        editor.setFormatStrategy(new BoldStrategy());
                    } else if (formatChoice.equals("I")) {
                        editor.setFormatStrategy(new ItalicStrategy());
                    } else if (formatChoice.equals("U")) {
                        editor.setFormatStrategy(new UnderlineStrategy());
                    } else {
                        System.out.println("Неверный выбор стратегии!");
                    }
                    break;
                case "3":
                    editor.saveDocument();
                    break;
                case "4":
                    editor.undo();
                    break;
                case "5":
                    running = false;
                    break;
                default:
                    System.out.println("Неизвестная команда!");
            }
        }
        System.out.println("\nВы завершил работу. До свидания.");
        scanner.close();
    }
}