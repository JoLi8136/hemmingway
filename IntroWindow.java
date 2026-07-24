package cartoon;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * This class creates the introduction window of the game, including the game's start screen,
 * pages of the story, and the play button.
 */
public class IntroWindow {
    private StackPane stack;
    private int pg;
    private ImageView pg1;
    private ImageView pg2;
    private ImageView pg3;
    private ImageView pg4;
    private ImageView pg5;
    private ImageView playWindow;
    private Button playButton;

    /**
     * The class constructor which calls the methods that create the panes which further creates
     * the screen.
     */
    public IntroWindow(Stage stage) {
        createIntroScene(stage);
        createStartButton();
        createPlayButton(stage);
    }

    /**
     * This method creates the intro screen by creating a StackPane which all serves as the
     * Parent of all the other nodes and then adding the screen image.
     */
    public void createIntroScene(Stage stage) {
        this.stack = new StackPane();
        this.stack.setStyle(Constants.MAIN_PANE_COLOR);
        Scene introScene = new Scene(stack, Constants.SCENE_WIDTH, Constants.SCENE_HEIGHT);
        ImageView screen = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon" +
            "/Images/StartScreen.PNG");
        screen.setSmooth(true);
        screen.setCache(true);
        this.stack.getChildren().add(screen);
        stage.setScene(introScene);
    }

    /**
     * This method creates the start button displayed at the start screen.
     */
    private void createStartButton() {
        ImageView start = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon" +
                "/Images/StartButton.png");
        start.setFitWidth(Constants.BUTTON_WIDTH);
        start.setFitHeight(Constants.BUTTON_HEIGHT);
        start.setPreserveRatio(true);
        Button button = new Button();
        button.setAlignment(Pos.TOP_CENTER);
        button.setStyle(Constants.MAIN_PANE_COLOR);
        button.setGraphic(start);
        this.stack.getChildren().add(button);
        this.stack.setAlignment(button, Pos.BOTTOM_CENTER);
        button.setOnAction((ActionEvent e) -> createWindow());
        button.setFocusTraversable(false);
    }

    /**
     * This method creates the darkened transparent purple background for the window screen that
     * pops up with the story and the directions and calls the method createPage() which creates
     * these pages.
     */
    private void createWindow() {
        Pane windowPane = new Pane();
        windowPane.setStyle(Constants.OVERLAY_PANE_COLOR);
        HBox bP = createButtonPane();
        this.stack.getChildren().addAll(windowPane, bP);
        createPage();
        this.stack.setAlignment(bP, Pos.BOTTOM_CENTER);
        this.pg = 1;
    }

    /**
     * This method creates the button pane which allows the user to navigate through the story
     * and direction pages by pressing previous, next, or skip (which takes the user straight to
     * the play button page. When these buttons are pressed, they call the page() method which
     * sets a certain page's opacity to 100 depending on which navigation button was pressed.
     */
    private HBox createButtonPane() {
        HBox buttonPane = new HBox();
        buttonPane.setPrefSize(Constants.BUTTON_PANE_WIDTH, Constants.BUTTON_PANE_HEIGHT);
        buttonPane.setStyle(Constants.OVERLAY_PANE_COLOR);

        Button previous = new Button ("Previous");
        buttonPane.setMargin(previous, padding());
        previous.setOnAction(e -> {this.pg = Math.abs(this.pg - 1); page().setOpacity(100);});

        Button next = new Button("Next");
        buttonPane.setMargin(next, padding());
        next.isDefaultButton();
        next.setOnAction(e -> {this.pg = Math.abs(this.pg + 1); page().setOpacity(100);});

        Button skip = new Button("Skip");
        buttonPane.setMargin(skip, paddingSkip());
        skip.setOnAction(e -> {this.pg = 6; page().setOpacity(100);});

        buttonPane.setAlignment(Pos.BOTTOM_CENTER);
        buttonPane.setSpacing(Constants.MED_MARGINS);
        buttonPane.getChildren().addAll(previous, next, skip);

        return buttonPane;
    }

    /**
     * This helper method creates the padding for the previous and next button.
     */
    private Insets padding() {
        return new Insets(Constants.MED_MARGINS, Constants.SMALL_MARGINS, Constants.BIG_MARGINS,
                Constants.SMALL_MARGINS);
    }

    /**
     * This helper method creates the padding for the skip button.
     */
    private Insets paddingSkip() {
        return new Insets(Constants.MED_MARGINS, Constants.SMALL_MARGINS, Constants.BIG_MARGINS,
                Constants.BIG_MARGINS);
    }

    /**
     * This method creates the story and direction pages for the window screen.
     */
    private void createPage() {
        this.pg1 = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images" +
                "/Page1.png");
        this.pg1.setSmooth(true);
        this.pg1.setCache(true);
        this.pg1.setOpacity(100);

        this.pg2 = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images" +
                "/Page2.png");
        this.pg2.setSmooth(true);
        this.pg2.setCache(true);
        this.pg2.setOpacity(0);

        this.pg3 = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images" +
                "/Page3.png");
        this.pg3.setSmooth(true);
        this.pg3.setCache(true);
        this.pg3.setOpacity(0);

        this.pg4 = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images" +
                "/Page4.png");
        this.pg4.setSmooth(true);
        this.pg4.setCache(true);
        this.pg4.setOpacity(0);

        this.pg5 = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images" +
                "/Page5.png");
        this.pg5.setSmooth(true);
        this.pg5.setCache(true);
        this.pg5.setOpacity(0);

        this.playWindow = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images" +
                "/Page6.png");
        this.playWindow.setSmooth(true);
        this.playWindow.setCache(true);
        this.playWindow.setOpacity(0);

        this.stack.getChildren().addAll(this.pg1, this.pg2, this.pg3, this.pg4, this.pg5,
                this.playWindow, this.playButton);

    }

    /**
     * This method organizes the navigation of the story and direction pages for the window
     * screen by setting the opacity of the different pages to 0 or 100 depending on what page
     * needs to be displayed. This method is called in the createButtonPane() method and returns a
     * certain page.
     */
    private ImageView page() {
        switch (this.pg) {
            case 0:
                this.pg = 1;
                return this.pg1;
            case 1:
                this.pg2.setOpacity(0);
                this.pg3.setOpacity(0);
                this.pg4.setOpacity(0);
                this.pg5.setOpacity(0);
                this.playWindow.setOpacity(0);
                this.playButton.setOpacity(0);
                return this.pg1;
            case 2:
                this.pg3.setOpacity(0);
                this.pg4.setOpacity(0);
                this.pg5.setOpacity(0);
                this.playWindow.setOpacity(0);
                this.playButton.setOpacity(0);
                return this.pg2;
            case 3:
                this.pg4.setOpacity(0);
                this.pg5.setOpacity(0);
                this.playWindow.setOpacity(0);
                this.playButton.setOpacity(0);
                return this.pg3;
            case 4:
                this.pg5.setOpacity(0);
                this.playWindow.setOpacity(0);
                this.playButton.setOpacity(0);
                return this.pg4;
            case 5:
                this.playWindow.setOpacity(0);
                this.playButton.setOpacity(0);
                return this.pg5;
            default:
                this.pg = 6;
                this.playButton.setOpacity(100);
                return this.playWindow;
        }
    }

    /**
     * This method creates the play button which, once pressed, starts the game by setting
     * the stage to the scene returned by the createGameScene() method.
     */
    private void createPlayButton(Stage stage) {
        ImageView play = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon" +
                "/Images/PlayButton.png");
        play.setFitWidth(Constants.BUTTON_WIDTH);
        play.setFitHeight(Constants.BUTTON_HEIGHT);
        play.setPreserveRatio(true);
        play.setSmooth(true);
        play.setCache(true);

        this.playButton = new Button();
        this.playButton.setAlignment(Pos.TOP_CENTER);
        this.playButton.setGraphic(play);
        this.playButton.setOpacity(0);
        this.playButton.setOnAction(e -> stage.setScene(createGameScene()));
    }

    /**
     * This method creates a new scene for the start of the game and returns this scene when
     * called in the createPlayButton() method.
     */
    public Scene createGameScene() {
        PaneOrganizer organizer = new PaneOrganizer();
        return new Scene(organizer.getRoot(), Constants.SCENE_WIDTH, Constants.SCENE_HEIGHT);
    }
}
