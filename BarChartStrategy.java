package work4;

public class BarChartStrategy implements ChartStrategy {
    @Override
    public void displayChart(DataTable table) {
        System.out.println("Відображення [" + table.getTableName() + "] як Стовпчаста діаграма (Bar Chart):");
        table.getData().forEach((k, v) -> {
            System.out.print(k + ": ");
            for(int i = 0; i < v; i++) System.out.print("|");
            System.out.println(" (" + v + ")");
        });
    }
}