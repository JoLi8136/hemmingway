package cartoon;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Here's cartoon! Your first JavaFX assignment!
 * Before you start coding your cartoon, take a look at
 * the lecture slides and JavaFX Guide for all the
 * information you'll need (and more!).
 *
 * Please put your overall comments for the project here.
 *
 */

public class App extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Hemmingway's Fight for Survival");
        new IntroWindow(stage);
        stage.show();
    }
    public static void main(String[] argv) {
        launch(argv);
    }
}
