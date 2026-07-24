package cartoon;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * This class is my top-level logic class that handles all the instances of my other classes,
 * sets up my timeline, calls animations/transitions, and organizes all aspects of winning or
 * losing the game.
 */
public class Cartoon {

    private Pane enemyPane;
    private Pane pumpkinPane;
    private Hemmingway hem;
    private Label label;
    private Label scoreBoard;
    private ArrayList<Enemy> enemies;
    private ArrayList<Enemy> caughtEnemies;
    private ProgressBar missesBar;
    private int secs;
    private int min;
    private int score;
    private int keyMisses;
    private int strikes;
    private double fq;
    private ImageView win;
    private ImageView strike1;
    private ImageView strike2;
    private ImageView strike3;
    private Timeline timeline;
    private Timeline generate;
    private Timeline animation;
    private Timeline frequency;

    /**
     * The class constructor calls all the methods that create all the other components of my game
     * like Hemmingway, the enemies, the quit and reset button, strikes, and the timelines. Then
     * they add them to their respective panes.
     */
    public Cartoon(HBox barPane, Pane enemyPane, Pane pumpkinPane) {
        this.enemyPane = enemyPane;

        this.variablesForEnemy();
        this.createHemmingway(pumpkinPane);
        this.createButtonLabel(barPane);
        this.createStrikes(pumpkinPane);
        this.createStatusBar(pumpkinPane);

        this.setUpTimeline();
        this.setUpAnimation();
        this.setUpEnemyFall();
        this.setUpFrequency();
    }

    /**
     * This method creates an instance of Hemmingway and instantiates an instance variable with
     * the pane from the method's parameter.
     */
    private void createHemmingway(Pane pumpkinPane) {
        this.hem = new Hemmingway(pumpkinPane);
        this.pumpkinPane = pumpkinPane;
    }

    /**
     * This method creates the strikes, instantiates the respective instance variables, and add
     * them to the pane at 0 opacity, so they can appear later.
     */
    private void createStrikes(Pane pumpkinPane) {
        this.strikes = 0;

        Image pic = new Image("file:/Users/joli/Desktop/cs15/src/cartoon/Images/MissedEnemy.PNG");
        this.strike1 = new ImageView(pic);
        this.strike1.setFitWidth(Constants.STRIKES_DIMEN);
        this.strike1.setFitHeight(Constants.STRIKES_DIMEN);
        this.strike1.setPreserveRatio(true);
        this.strike1.setX(Constants.STRIKE1_XLOC);
        this.strike1.setY(Constants.STRIKES_YLOC);
        this.strike1.setCache(true);
        this.strike1.setSmooth(true);
        this.strike1.setOpacity(0);

        this.strike2 = new ImageView(pic);
        this.strike2.setFitWidth(Constants.STRIKES_DIMEN);
        this.strike2.setFitHeight(Constants.STRIKES_DIMEN);
        this.strike2.setPreserveRatio(true);
        this.strike2.setX(Constants.STRIKE2_XLOC);
        this.strike2.setY(Constants.STRIKES_YLOC);
        this.strike2.setCache(true);
        this.strike2.setSmooth(true);
        this.strike2.setOpacity(0);

        this.strike3 = new ImageView(pic);
        this.strike3.setFitWidth(Constants.STRIKES_DIMEN);
        this.strike3.setFitHeight(Constants.STRIKES_DIMEN);
        this.strike3.setPreserveRatio(true);
        this.strike3.setX(Constants.STRIKE3_XLOC);
        this.strike3.setY(Constants.STRIKES_YLOC);
        this.strike3.setCache(true);
        this.strike3.setSmooth(true);
        this.strike3.setOpacity(0);

        pumpkinPane.getChildren().addAll(this.strike1, this.strike2, this.strike3);
    }

    /**
     * This method instantiates all the needed instance variables for creating the enemy, moving
     * the enemy, and tracking the end of the game. Then it creates an instance of enemy by
     * calling the generateEnemy() method.
     */
    private void variablesForEnemy() {
        this.enemies = new ArrayList<>();
        this.caughtEnemies = new ArrayList<>();

        this.fq = Constants.SPEED_START;

        this.keyMisses = 0;
        this.win = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images/WinGame.png");

        this.generateEnemy();

        this.enemyPane.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
        this.enemyPane.setFocusTraversable(true);
    }

    /**
     * This method creates the quit and reset button, as well as the time elapsed label and score
     * board that displayed on the barPane that they are added to. It also instantiates all the
     * instance variables that change to update the score and time.
     */
    private void createButtonLabel(HBox barPane) {
        Button quitButton = new Button("Quit");
        quitButton.setPadding(new Insets(Constants.SMALL_MARGINS, Constants.MED_MARGINS,
                Constants.SMALL_MARGINS, Constants.MED_MARGINS));
        quitButton.isCancelButton();
        Button resetButton = new Button("Reset");
        resetButton.setPadding(new Insets(Constants.SMALL_MARGINS, Constants.MED_MARGINS,
                Constants.SMALL_MARGINS, Constants.MED_MARGINS));

        this.scoreBoard = new Label("Score: 0 pts");
        this.scoreBoard.setFont(Constants.FONT);
        this.scoreBoard.setTextFill(Constants.LABEL_COLOR);
        this.scoreBoard.setPadding(new Insets(Constants.SMALL_MARGINS, Constants.BAR_MED_MARGINS,
                Constants.SMALL_MARGINS, Constants.BAR_BIGGER_MARGINS));
        this.score = 0;

        this.label = new Label("Time Elapsed: 00:00");
        this.label.setFont(Constants.FONT);
        this.label.setTextFill(Constants.LABEL_COLOR);
        this.label.setPadding(new Insets(Constants.SMALL_MARGINS, Constants.BAR_SMALL_MARGINS,
                Constants.SMALL_MARGINS, Constants.BAR_MED_MARGINS));
        this.secs = 0;
        this.min = 0;

        barPane.getChildren().addAll(quitButton, resetButton, this.scoreBoard, this.label);
        barPane.setSpacing(20);

        quitButton.setOnAction((ActionEvent e) -> System.exit(0));
        barPane.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
        quitButton.setFocusTraversable(false);

        resetButton.setOnAction((ActionEvent e) -> reset());
        resetButton.setFocusTraversable(false);
    }

    /**
     * This method creates the status bar which reflects how many keys have been missed.
     */
    public void createStatusBar(Pane pumpkinPane) {
        this.missesBar = new ProgressBar(0);
        this.missesBar.setTranslateX(585);
        this.missesBar.setTranslateY(65);
        this.missesBar.setStyle(Constants.STATUS_COLOR);
        pumpkinPane.getChildren().add(this.missesBar);
    }

    /**
     * This method handles all actions with key presses and thus tracks if the correct key was
     * pressed for the particular enemy. If it was correct, the enemy disappears, gets removed
     * from the enemies arrayList, added to the caught arrayList and an animation of
     * Hemmingway waving his arms plays. If the key was incorrect, it adds to the keyMisses
     * counter which tracks the number of key misses and displays them in a progress bar. If there
     * are more than 100 key misses then it stops the game (all the timelines) and displays a
     * Game Over screen specific to the situation.
     */
    private void handleKeyPress(KeyEvent e) {
        if (e.getCode() == KeyCode.ESCAPE) { System.exit(0); }
        Iterator<Enemy> keyIter = this.enemies.iterator();
        while (keyIter.hasNext()) {
            Enemy currentEnemy = keyIter.next();
            if (e.getCode() == currentEnemy.getExpectedKeyPress()) {
                currentEnemy.fadeTransition(this.enemyPane);
                this.hem.move();
                this.score += 10;
                this.caughtEnemies.add(currentEnemy);
                keyIter.remove();
            } else if (this.keyMisses > 100) {
                this.stopGame();
                this.gameOver(new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images/MissedKeys.png"));
            } else {
                this.score -=5;
                this.keyMisses ++;
                this.missesBar.setProgress((double)this.keyMisses/100);
            }
        }
       e.consume();
    }

    /**
     * This method clears the caughtEnemies arrayList to ensure that the program doesn't overload
     * and delay to removal thus allowing the enemy fade transition to play.
     */
    private void clearCaughtEnemies() {
        this.caughtEnemies.clear();
    }

    /**
     * This method sets up the timeline that the generation of the enemy relies on. The duration of
     * the timeline changes depending on how much time has passed which thus increases the
     * frequency of the enemies and, in a way, the speed of the game.
     */
    private void setUpEnemyFall () {
        KeyFrame kf = new KeyFrame(Duration.seconds(this.fq),
                (ActionEvent e) -> this.generateEnemy());
        this.generate = new Timeline(kf);
        this.generate.setCycleCount(Animation.INDEFINITE);
        this.generate.play();
    }

    /**
     * This method generates the enemy by creating an instance of the Enemy class and adds it to
     * the enemies arraylist.
     */
    private void generateEnemy() {
        Enemy enemy = new Enemy(this.enemyPane);
        this.enemies.add(enemy);
    }

    /**
     * This method sets up the timeline that the enemy falling animation relies on. The duration is
     */
    private void setUpAnimation() {
        KeyFrame kf = new KeyFrame(Duration.millis(1),
                (ActionEvent e) -> this.updateCartoon());
        this.animation = new Timeline(kf);
        this.animation.setCycleCount(Animation.INDEFINITE);
        this.animation.play();
    }

    /**
     * This method is called every millisecond as per the animation timeline and calls the
     * Enemy specific move() method from the Animatable interface to make the enemy fall. This
     * method also checks if the enemy has fallen past the Pumpkin pane threshold which means
     * that the correct key press was not pressed before it could be caught. If so, the enemy
     * instance is removed from the enemyPane, an animation of Hemmingway's eyes widening and his
     * tooth wiggling plays, the strikes counter increases and a switch statement checks if there
     * are three strikes at full opacity which stops the game (all the timelines) and displays the
     * situation specific Game Over screen.
     */
    private void updateCartoon() {
        for (Enemy currentEnemy : this.enemies) { currentEnemy.move(); }
        Iterator<Enemy> timeIter = this.enemies.iterator();
        while (timeIter.hasNext()) {
            Enemy currentEnemy = timeIter.next();
            if (currentEnemy.getYLoc() > Constants.Y_THRESHOLD) {
                this.hem.missedEnemyAnimation();
                this.strikes++;
                timeIter.remove();
                this.enemyPane.getChildren().remove(currentEnemy);
                switch (this.strikes) {
                    case 0:
                        break;
                    case 1:
                        this.strike1.setOpacity(100);
                        break;
                    case 2:
                        this.strike2.setOpacity(100);
                        break;
                    default:
                        this.strike3.setOpacity(100);
                        this.stopGame();
                        this.gameOver(new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images/GameOver" +
                                ".png"));
                        break;
                }
            }
        }
    }

    /**
     * This method sets up the timeline that the timer relies on. The duration of
     * the timeline changes depending on how much time has passed which thus increases the
     * frequency of the enemies and, in a way, the speed of the game.
     */
    private void setUpTimeline() {
        KeyFrame kf = new KeyFrame(Duration.seconds(1),
                (ActionEvent e) -> this.updateTime());
        this.timeline = new Timeline(kf);
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timeline.play();
    }

    /**
     * This method sets up the timeline that the enemy falling animation relies on. The duration of
     * the timeline changes depending on how much time has passed which thus increases the
     * frequency of the enemies and, in a way, the speed of the game.
     */
    private void updateTime() {
        this.secs ++;
        if (this.secs == 60) {
            this.secs = 0;
            this.min += 1;
        }
        this.label.setText("Time Elapsed: " + this.formatTime());
        this.scoreBoard.setText("Score: " + this.score + " pts");

        if (this.score <= -50) {
            this.stopGame();
            this.gameOver(new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images/LowScore" +
                    ".png"));
        } else if (this.score >= 500) {
                this.stopGame();
                this.gameOver(this.win);
        }
    }

    /**
     * This helper method formats the time set based on this.min and this.secs.
     */
    private String formatTime() {
        return String.format("%02d:%02d", this.min, this.secs);
    }

    /**
     * This method sets up the timeline that the enemy falling animation relies on. The duration of
     * the timeline changes depending on how much time has passed which thus increases the
     * frequency of the enemies and, in a way, the speed of the game.
     */
    private void setUpFrequency() {
        KeyFrame kf = new KeyFrame(Duration.seconds(10),
                (ActionEvent e) -> { this.generate.stop(); this.setUpEnemyFall(); newFrequency(); clearCaughtEnemies(); });
        this.frequency = new Timeline(kf);
        this.frequency.setCycleCount(Animation.INDEFINITE);
        this.frequency.play();
    }

    /**
     * This helper method set the frequency of the enemies generated by decreasing the amount of
     * time in between each enemy generated. Once the time (this.fq) has gotten to 0.5 seconds,
     * the duration is set to the minimum time between the generated enemies which is 0.4 seconds.
     */
    private void newFrequency() {
        if (this.fq == 0.5 || this.fq == Constants.SPEED) {
            this.fq = Constants.SPEED;
        } else {
            this.fq = this.fq - Constants.SPEED_OFFSET;
        }
    }

    /**
     * This method resets all the game functions by setting all the instance variables to the
     * beginning game values, clearing the panes of their nodes, setting the panes to the colors
     * of the game over screen, clearing the ArrayLists, restarts the timelines by calling
     * stopGame(), and creating a new instance of Hemmingway and the strikes.
     */
    public void reset() {
        this.fq = 2.0;
        this.secs = 0;
        this.min = 0;
        this.score = 0;
        this.strikes = 0;

        this.enemyPane.getChildren().clear();
        this.pumpkinPane.getChildren().clear();
        this.enemyPane.setStyle(Constants.MAIN_PANE_COLOR);
        this.pumpkinPane.setStyle(Constants.MAIN_PANE_COLOR);

        this.enemies.clear();
        this.caughtEnemies.clear();

        this.stopGame();

        this.createHemmingway(this.pumpkinPane);
        this.createStrikes(this.pumpkinPane);
        this.createStatusBar(this.pumpkinPane);
        this.setUpTimeline();
        this.setUpAnimation();
        this.setUpEnemyFall();
        this.setUpFrequency();
    }

    /**
     * This method stops the game by stopping the timelines.
     */
    public void stopGame() {
        this.generate.stop();
        this.timeline.stop();
        this.animation.stop();
        this.frequency.stop();
    }

    /**
     * This method displays the game over screen depending on the Image passed through the
     * parameter (which changes depending on the situation).
     */
    public void gameOver(ImageView end) {
        end.setFitWidth(Constants.SCENE_WIDTH);
        end.setFitHeight(Constants.SCENE_HEIGHT);
        end.setPreserveRatio(true);
        end.setCache(true);
        end.setSmooth(true);
        this.enemyPane.getChildren().add(end);
        this.pumpkinPane.setStyle(Constants.LIGHT_PANE_COLOR);
        if (end.equals(this.win)) {
            this.hem.winningAnimation();
        } else {
            this.hem.losingAnimation();
        }
    }
}
