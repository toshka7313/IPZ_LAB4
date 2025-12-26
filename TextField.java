package work4;

public class TextField extends GuiElement {
    private String text;

    public TextField(int id, String name, String initialText) {
        super(id, name);
        this.text = initialText;
    }

    public void setText(String text) {
        this.text = text;
        System.out.println("Текст у полі [" + name + "] змінено на: " + text);
        notifyListeners("textChanged");
    }

    public String getText() {
        return text;
    }
}