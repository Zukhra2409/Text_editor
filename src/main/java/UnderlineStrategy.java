public class UnderlineStrategy implements TextFormatStrategy {
    @Override
    public String format(String text) {
        return "__" + text + "__";
    }

    @Override
    public String getName() {
        return "Underline";
    }
}