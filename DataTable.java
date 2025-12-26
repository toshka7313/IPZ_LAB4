package work4;

import java.util.HashMap;
import java.util.Map;

public class DataTable {
    private String tableName;
    private Map<String, Double> data;
    private ChartStrategy chartStrategy;

    public DataTable(String tableName) {
        this.tableName = tableName;
        this.data = new HashMap<>();
    }

    public void addData(String category, Double value) {
        data.put(category, value);
    }

    public Map<String, Double> getData() {
        return data;
    }

    public String getTableName() {
        return tableName;
    }

    public void setChartStrategy(ChartStrategy chartStrategy) {
        this.chartStrategy = chartStrategy;
        System.out.println("\n--- Встановлено нову стратегію відображення ---");
    }

    public void display() {
        if (chartStrategy == null) {
            System.out.println("Стратегію не обрано!");
            return;
        }
        chartStrategy.displayChart(this);
    }
}