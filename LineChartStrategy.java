package work4;

public class LineChartStrategy implements ChartStrategy {
    @Override
    public void displayChart(DataTable table) {
        System.out.println("Відображення [" + table.getTableName() + "] як Лінійна діаграма (Line Chart):");
        System.out.println("   ^");
        table.getData().forEach((k, v) -> {
            System.out.println("   |   * (" + k + ", " + v + ")");
        });
        System.out.println("   +----------------->");
    }
}