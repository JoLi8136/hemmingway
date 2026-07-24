package cartoon;

import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

/**
 * This class creates all the panes and passes them to my top-level logic class, Cartoon.
 */
public class PaneOrganizer {
    private BorderPane root;

    /**
     * The class constructor creates the root BorderPane(), instantiates all the other panes,
     * and create a new instance of Cartoon.
     */
    public PaneOrganizer(){
        this.root = new BorderPane();
        this.root.setStyle(Constants.MAIN_PANE_COLOR);
        Pane enemyPane = new Pane();
        this.createEnemyPane(enemyPane);
        HBox barPane = new HBox();
        this.createBarPane(barPane);
        Pane pumpkinPane = new Pane();
        this.createPumpkinPane(pumpkinPane);
        new Cartoon(barPane, enemyPane, pumpkinPane);
    }

    /**
     * This helper method returns the previously created BorderPane root.
     */
    public BorderPane getRoot() {
        return this.root;
    }

    /**
     * This method styles and organizes the previously created BarPane.
     */
    private void createBarPane(HBox barPane) {
        barPane.setPrefSize(Constants.BUTTON_PANE_WIDTH, Constants.BUTTON_PANE_HEIGHT);
        barPane.setStyle(Constants.BUTTON_PANE_COLOR);
        this.root.setTop(barPane);
        barPane.setAlignment(Pos.CENTER);
    }

    /**
     * This method styles and organizes the previously created PumpkinPane.
     */
    private void createPumpkinPane(Pane pumpkinPane) {
        pumpkinPane.setPrefSize(Constants.PUMPKIN_PANE_WIDTH, Constants.PUMPKIN_PANE_HEIGHT);
        pumpkinPane.setStyle(Constants.MAIN_PANE_COLOR);
        this.root.setBottom(pumpkinPane);
    }

    /**
     * This method styles and organizes the previously created EnemyPane.
     */
    private void createEnemyPane(Pane enemyPane) {
        enemyPane.setPrefSize(Constants.ENEMY_PANE_WIDTH, Constants.ENEMY_PANE_HEIGHT);
        enemyPane.setStyle(Constants.MAIN_PANE_COLOR);
        this.root.setCenter(enemyPane);
    }

}
