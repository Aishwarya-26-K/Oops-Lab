import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;
import java.util.Random;
public class RealTimeChart extends Application {
 private int xSeriesData = 0;
 private XYChart.Series<Number, Number> series;
 private Random random = new Random();
 @Override
 public void start(Stage stage) {
 stage.setTitle("Real-Time Data Visualization in JavaFX");
 final NumberAxis xAxis = new NumberAxis();
 final NumberAxis yAxis = new NumberAxis();
 xAxis.setLabel("Time (seconds)");
 yAxis.setLabel("Sensor Value");
 final LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
 lineChart.setTitle("Live Data Stream - Sensor Monitor");
 series = new XYChart.Series<>();
 series.setName("Sensor Data");
 lineChart.getData().add(series);
 Scene scene = new Scene(lineChart, 800, 600);
 stage.setScene(scene);
 stage.show();
 // Update chart in real-time
 new AnimationTimer() {
 @Override
 public void handle(long now) {
 double newValue = 20 + random.nextDouble() * 10;
 series.getData().add(new XYChart.Data<>(xSeriesData++, newValue));
 // Keep last 20 points visible
 if (series.getData().size() > 20) {
 series.getData().remove(0);
 }
 }
 }.start();
 }
 public static void main(String[] args) {
 launch(args);
 }
}