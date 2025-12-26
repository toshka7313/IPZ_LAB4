package work4;

public class ActionHandler implements EventListener {
    @Override
    public void handleEvent(String eventType, GuiElement source) {
        if ("click".equals(eventType)) {
            System.out.println("[ACTION]: Виконую дію кліку для " + source.getName());
        } else if ("close".equals(eventType)) {
            System.out.println("[ACTION]: Очищую ресурси після закриття " + source.getName());
        }
    }
}