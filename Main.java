package work4;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 1 (OBSERVER) ===\n");

        // 1. Створення GUI елементів
        Window appWindow = new Window(1, "MainAppWindow");
        Button okButton = new Button(2, "OkButton");
        TextField userField = new TextField(3, "UsernameField", "");

        appWindow.addElement(okButton);
        appWindow.addElement(userField);

        // 2. Створення слухачів
        Logger logger = new Logger();
        ActionHandler actionHandler = new ActionHandler();

        // 3. Підписка слухачів
        appWindow.addListener(logger);
        okButton.addListener(logger);
        userField.addListener(logger);

        appWindow.addListener(actionHandler);
        okButton.addListener(actionHandler);

        // 4. Виклик подій
        userField.setText("Student_123");
        System.out.println();

        okButton.click();
        System.out.println();

        appWindow.close();

        System.out.println("\n==========================================\n");
        System.out.println("=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 2 (STRATEGY) ===\n");

        // 1. Створення контексту
        DataTable stats = new DataTable("Статистика Успішності");
        stats.addData("Мат.Аналіз", 10.0);
        stats.addData("Програмування", 12.0);
        stats.addData("Фізика", 8.0);

        // 2. Використання різних стратегій
        stats.setChartStrategy(new BarChartStrategy());
        stats.display();

        stats.setChartStrategy(new PieChartStrategy());
        stats.display();

        stats.setChartStrategy(new LineChartStrategy());
        stats.display();
    }
}