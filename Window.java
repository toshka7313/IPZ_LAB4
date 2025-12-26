package work4;

import java.util.ArrayList;
import java.util.List;

public class Window extends GuiElement {
    private List<GuiElement> children;

    public Window(int id, String name) {
        super(id, name);
        this.children = new ArrayList<>();
    }

    public void addElement(GuiElement element) {
        children.add(element);
    }

    public void close() {
        System.out.println("Вікно [" + name + "] закривається...");
        notifyListeners("close");
        this.visible = false;
    }
}