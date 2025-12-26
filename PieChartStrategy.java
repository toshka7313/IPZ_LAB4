package work4;

public class PieChartStrategy implements ChartStrategy {
    @Override
    public void displayChart(DataTable table) {
        System.out.println("Відображення [" + table.getTableName() + "] як Кругова діаграма (Pie Chart):");
        System.out.println("(Уявна візуалізація секторів круга)");
        table.getData().forEach((k, v) -> {
            System.out.println(" -- Сектор " + k + ": " + v + "%");
        });
    }
}
