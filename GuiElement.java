package work4;

import java.util.ArrayList;
import java.util.List;

public abstract class GuiElement {
    protected int id;
    protected String name;
    protected boolean visible;

    // Список спостерігачів
    private List<EventListener> listeners = new ArrayList<>();

    public GuiElement(int id, String name) {
        this.id = id;
        this.name = name;
        this.visible = true;
    }

    public void show() {
        this.visible = true;
        System.out.println("Елемент [" + name + "] відображено.");
    }

    public void hide() {
        this.visible = false;
        System.out.println("Елемент [" + name + "] приховано.");
    }

    public void addListener(EventListener listener) {
        listeners.add(listener);
    }

    public void removeListener(EventListener listener) {
        listeners.remove(listener);
    }

    protected void notifyListeners(String eventType) {
        System.out.println(">>> Подія '" + eventType + "' на елементі [" + name + "]");
        for (EventListener listener : listeners) {
            listener.handleEvent(eventType, this);
        }
    }

    public String getName() {
        return name;
    }
}
