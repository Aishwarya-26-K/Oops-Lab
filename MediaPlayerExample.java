import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import java.io.File;
public class MediaPlayerExample extends Application {
 @Override
 public void start(Stage primaryStage) {
 // Path to media file (change path to your local video/audio)
 String path = "sample.mp4"; // Or "sample.mp3"
 Media media = new Media(new File(path).toURI().toString());
 MediaPlayer mediaPlayer = new MediaPlayer(media);
 MediaView mediaView = new MediaView(mediaPlayer);
 // Control Buttons
 Button playBtn = new Button("▶ Play");
 Button pauseBtn = new Button("⏸ Pause");
 Button stopBtn = new Button("⏹ Stop");
 playBtn.setOnAction(e -> mediaPlayer.play());
 pauseBtn.setOnAction(e -> mediaPlayer.pause());
 stopBtn.setOnAction(e -> mediaPlayer.stop());
 HBox controls = new HBox(10, playBtn, pauseBtn, stopBtn);
 BorderPane root = new BorderPane();
 root.setCenter(mediaView);
 root.setBottom(controls);
 Scene scene = new Scene(root, 640, 400);
 primaryStage.setTitle("JavaFX Media Player Example");
 primaryStage.setScene(scene);
 primaryStage.show();
 }
 public static void main(String[] args) {
 launch(args);
 }
}