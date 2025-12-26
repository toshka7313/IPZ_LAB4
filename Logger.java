package work4;

public class Logger implements EventListener {
    @Override
    public void handleEvent(String eventType, GuiElement source) {
        System.out.println("[LOGGER]: Отримано подію '" + eventType + "' від елемента " + source.getName());
    }
}
