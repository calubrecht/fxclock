package fxclock;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FxClock extends Application {
    DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("MMM dd h:mm:ss a");

    Scene scene;

    @Override
    public void start(Stage stage) {
        int w = 240;
        int h = 33;

        Label dateLabel = new Label("");
        dateLabel.setPrefWidth(w);
        dateLabel.setPrefHeight(h);
        dateLabel.setAlignment(Pos.CENTER);

        dateLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        FlowPane flow = new FlowPane(Orientation.VERTICAL);
        flow.getChildren().add(new StackPane(dateLabel));
        scene = new Scene(flow, w, h);

        Thread timer = new Thread(() -> {
            try {
                String lastTime = "";
                while (true) {
                    String newTime = LocalDateTime.now().format(myFormatObj);
                    if (!newTime.equals(lastTime)) {
                        Platform.runLater(() ->  dateLabel.setText(newTime));
                    }
                    Thread.sleep(50);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        timer.setDaemon(true);
        timer.start();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setAlwaysOnTop(true);
        stage.getIcons().add(new Image(this.getClass().getClassLoader().getResourceAsStream("clock.png")));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}
