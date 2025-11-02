public class ItalicStrategy implements TextFormatStrategy {
    @Override
    public String format(String text) {
        return "_" + text + "_";
    }
    @Override
    public String getName() {
        return "Italic";
    }
}