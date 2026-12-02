package view;

import controller.Controller;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.InputStream;

public class PetView extends Application {
    private static final int CANVAS_SIZE = 400;
    private static final int PET_SIZE = 40;

    private Canvas canvas;
    private GraphicsContext gc;
    private Controller controller;
    private Image petImage;

    @Override
    public void init() {
        controller = new Controller(this, CANVAS_SIZE / 2.0, CANVAS_SIZE / 2.0);
    }

    @Override
    public void start(Stage primaryStage) {
        InputStream stream = getClass().getResourceAsStream("/pet.png");
        if (stream != null) {
            petImage = new Image(stream);
        }

        canvas = new Canvas(CANVAS_SIZE, CANVAS_SIZE);
        gc = canvas.getGraphicsContext2D();

        canvas.setOnMouseMoved(event -> controller.setTarget(event.getX(), event.getY()));
        canvas.setOnMouseExited(event -> controller.stopPet());

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, CANVAS_SIZE, CANVAS_SIZE);
        primaryStage.setTitle("Virtual Pet");
        primaryStage.setScene(scene);
        primaryStage.show();

        updateCanvas(controller.getPetX(), controller.getPetY());

        new AnimationTimer() {
            @Override
            public void handle(long now) {
                controller.update();
            }
        }.start();
    }

    public void updateCanvas(double petX, double petY) {
        gc.clearRect(0, 0, CANVAS_SIZE, CANVAS_SIZE);

        double drawX = petX - PET_SIZE / 2.0;
        double drawY = petY - PET_SIZE / 2.0;

        if (petImage != null) {
            gc.drawImage(petImage, drawX, drawY, PET_SIZE, PET_SIZE);
        } else {
            gc.setFill(Color.ORANGE);
            gc.fillOval(drawX, drawY, PET_SIZE, PET_SIZE);
        }
    }
}