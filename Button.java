package work4;

public class Button extends GuiElement {

    public Button(int id, String name) {
        super(id, name);
    }

    public void click() {
        System.out.println("Користувач натиснув кнопку [" + name + "]");
        notifyListeners("click");
    }
}
