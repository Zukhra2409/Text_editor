public class BoldStrategy implements TextFormatStrategy {
    @Override
    public String format(String text) {
        return "**" + text + "**";
    }
    @Override
    public String getName() {
        return "Bold";
    }
}