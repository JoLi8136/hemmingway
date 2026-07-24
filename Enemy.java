package cartoon;

import javafx.animation.FadeTransition;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

/**
 * This class is my Enemy class that implements methods from the interface Animatable.
 */
public class Enemy implements Animatable{
    private Ellipse pumEnemy;
    private Ellipse pkEnemy;
    private Ellipse inEnemy;
    private Rectangle stemEnemy;
    private Polygon triangle;
    private Rectangle rect;
    private Rectangle diamond;
    private Circle circle;
    private ImageView face;
    private Color fillColor;
    private Color strokeColor;
    private KeyCode expectedKeyPress;
    private FadeTransition ft;
    private double y;

    /**
     * The class constructor calls the setUp() method which creates the Enemy and adds it to the
     * enemyPane.
     */
    public Enemy(Pane enemyPane) {
        this.setUp(enemyPane);
    }

    /**
     * This method prepares the randomized color for the different enemies and thus defines the
     * expectedKeyPress.
     */
    public void prepEnemy(int coords) {
        int num = (int)(10 * Math.random());
        switch (num) {
            case 0: case 1:
                this.fillColor = Color.DARKRED;
                this.strokeColor = Color.MAROON;
                this.expectedKeyPress = KeyCode.RIGHT;
                break;
            case 2: case 3: case 4:
                this.fillColor = Color.DARKORCHID;
                this.strokeColor = Color.DARKMAGENTA;
                this.expectedKeyPress = KeyCode.DOWN;
                break;
            case 5: case 6: case 7:
                this.fillColor = Color.YELLOWGREEN;
                this.strokeColor = Color.OLIVEDRAB;
                this.expectedKeyPress = KeyCode.UP;
                break;
            case 8: case 9:
                this.fillColor = Color.ROYALBLUE;
                this.strokeColor = Color.DARKBLUE;
                this.expectedKeyPress = KeyCode.LEFT;
                break;
            default:
                break; }
    }

    /**
     * This helper method returns this.expectedKeyPress which is defined depending on the shape
     * created.
     */
    public KeyCode getExpectedKeyPress() { return this.expectedKeyPress; }

    /**
     * This method calls prepEnemy(), creates the Enemy by creating every shape that makes up the
     * composite shape, adds all the shapes to the enemyPane at the designated randomized
     * x-coordinate (coords)  color and shape (set at their randomized coordinates passed through
     * the method as a parameter) for the different enemies and thus defines the expectedKeyPress.
     */
    @Override
    public void setUp(Pane enemyPane) {
        int coords = (int) ((Math.random() * (655 - 40)) + 40);

        this.prepEnemy(coords);

        this.pumEnemy = new Ellipse(coords
                , Constants.ENEMY_YLOC,
                Constants.ENEMY_XRAD, Constants.ENEMY_YRAD);
        this.pumEnemy.setFill(Constants.HEM_DARK_COLOR);
        this.pumEnemy.setStroke(Constants.STEM_COLOR);
        this.pumEnemy.setStrokeWidth(Constants.STROKE_WIDTH);

        this.pkEnemy = new Ellipse(coords
                - Constants.ENEMY_PKIN_OFFSET,
                Constants.ENEMY_YLOC,
                Constants.ENEMY_XRAD, Constants.ENEMY_YRAD);
        this.pkEnemy.setFill(Constants.HEM_DARK_COLOR);
        this.pkEnemy.setStroke(Constants.STEM_COLOR);
        this.pkEnemy.setStrokeWidth(Constants.STROKE_WIDTH);

        this.inEnemy = new Ellipse(coords
                + Constants.ENEMY_PKIN_OFFSET, Constants.ENEMY_YLOC,
                Constants.ENEMY_XRAD, Constants.ENEMY_YRAD);
        this.inEnemy.setFill(Constants.HEM_DARK_COLOR);
        this.inEnemy.setStroke(Constants.STEM_COLOR);
        this.inEnemy.setStrokeWidth(Constants.STROKE_WIDTH);

        this.stemEnemy = new Rectangle(coords
                - Constants.ENEMY_STEM_XOFFSET,
                Constants.ENEMY_YLOC - Constants.ENEMY_STEM_YOFFSET, Constants.ENEMY_STEM_WIDTH,
                Constants.ENEMY_STEM_HEIGHT);
        this.stemEnemy.setFill(Constants.STEM_COLOR);

        this.circle = new Circle(coords,
                Constants.ENEMY_YLOC,
                Constants.ENEMY_RAD);
        this.circle.setFill(this.fillColor);
        this.circle.setStroke(this.strokeColor);
        this.circle.setStrokeWidth(Constants.STROKE_WIDTH);

        this.rect = new Rectangle(coords - Constants.ENEMY_RECT_XOFFSET,
                Constants.ENEMY_YLOC - Constants.ENEMY_DM_YOFFSET,
                Constants.ENEMY_RECT_WIDTH,
                Constants.ENEMY_RECT_HEIGHT);
        this.rect.setFill(this.fillColor);
        this.rect.setStroke(this.strokeColor);
        this.rect.setStrokeWidth(Constants.STROKE_WIDTH);

        this.triangle = new Polygon(coords,
                Constants.ENEMY_YLOC - Constants.ENEMY_TRI_YOFFSET,
                coords - Constants.ENEMY_TRI_XOFFSET,
                Constants.ENEMY_YLOC + Constants.ENEMY_TRI_YOFFSET,
                coords + Constants.ENEMY_TRI_XOFFSET,
                Constants.ENEMY_YLOC + Constants.ENEMY_TRI_YOFFSET);
        this.triangle.setFill(this.fillColor);
        this.triangle.setStroke(this.strokeColor);
        this.triangle.setStrokeWidth(Constants.STROKE_WIDTH);

        this.diamond = new Rectangle(coords - Constants.ENEMY_DM_XOFFSET,
                Constants.ENEMY_YLOC - Constants.ENEMY_DM_YOFFSET,
                Constants.ENEMY_DM,
                Constants.ENEMY_DM);
        this.diamond.setRotate(Constants.ENEMY_DM_ROTATE);
        this.diamond.setFill(this.fillColor);
        this.diamond.setStroke(this.strokeColor);
        this.diamond.setStrokeWidth(Constants.STROKE_WIDTH);

        this.face = new ImageView("file:/Users/joli/Desktop/cs15/src/cartoon/Images/EnemyFace.PNG");
        this.face.setFitWidth(Constants.ENEMY_FACE_DIMEN);
        this.face.setFitHeight(Constants.ENEMY_FACE_DIMEN);
        this.face.setPreserveRatio(true);
        this.face.setX(coords - Constants.ENEMY_FACE_XOFFSET);
        this.face.setY(Constants.ENEMY_YLOC);
        this.face.setCache(true);
        this.face.setOpacity(0);

        enemyPane.getChildren().addAll(this.pkEnemy, this.inEnemy, this.pumEnemy, this.stemEnemy,
                this.circle, this.rect, this.triangle, this.diamond, this.face);

        this.checkShape(enemyPane);
    }

    /**
     * This method adds the specific shape to the enemyPane depending on the color defined earlier.
     */
    public void checkShape(Pane enemyPane) {
        if (this.fillColor.equals(Color.DARKRED)) {
            enemyPane.getChildren().removeAll(this.rect, this.triangle, this.diamond);
        } else if (this.fillColor.equals(Color.DARKORCHID)) {
            enemyPane.getChildren().removeAll(this.circle, this.triangle, this.diamond);
        } else if (this.fillColor.equals(Color.YELLOWGREEN)) {
            enemyPane.getChildren().removeAll(this.circle, this.rect, this.diamond);
        } else if (this.fillColor.equals(Color.ROYALBLUE)) {
            enemyPane.getChildren().removeAll(this.circle, this.rect, this.triangle);
        }
    }

    /**
     * This method moves all the components of the composite shape (Enemy) down based on the 
     * this.y.
     */
    @Override
    public void setLoc() {
        this.pumEnemy.setCenterY(this.y);
        this.stemEnemy.setY(this.y - Constants.ENEMY_STEM_YOFFSET);
        this.pkEnemy.setCenterY(this.y);
        this.inEnemy.setCenterY(this.y);
        this.face.setY(this.y - Constants.ENEMY_FACE_YOFFSET);

        this.triangle.setTranslateY(this.y - Constants.ENEMY_YLOC);
        this.rect.setY(this.y - Constants.ENEMY_DM_YOFFSET);
        this.diamond.setY(this.y - Constants.ENEMY_DM_YOFFSET);
        this.circle.setCenterY(this.y);
    }

    /**
     * This method instantiates this.y and calls setLoc().
     */
    @Override
    public void move() {
        this.y = this.pumEnemy.getCenterY() + Constants.ENEMY_OFFSET;
        this.setLoc();
    }

    /**
     * This helper method returns this.y used typically as a y coordinate.
     */
    public double getYLoc() {
        return this.y;
    }

    /**
     * This method creates a new fade transition that fades out.
     */
    @Override
    public void transition() {
        this.ft = new FadeTransition(Duration.millis(Constants.HEM_ANIM_TIME));
        this.ft.setFromValue(1.0);
        this.ft.setToValue(0);
    }

    /**
     * This method plays the fade out animation which is called on all the shapes of the Enemy
     * composite shape. It also plays the brief fade in animation called on the face which is
     * displayed as the Enemy disappears. Then as the fade finishes, the enemy is removed from
     * the enemyPane.
     */
    public void fadeTransition(Pane enemypane) {
        this.transition();
        this.ft.setNode(this.pumEnemy);
        this.ft.play();
        this.transition();
        this.ft.setNode(this.stemEnemy);
        this.ft.play();
        this.transition();
        this.ft.setNode(this.pkEnemy);
        this.ft.play();
        this.transition();
        this.ft.setNode(this.inEnemy);
        this.ft.play();

        this.transition();
        this.ft.setNode(this.triangle);
        this.ft.play();
        this.transition();
        this.ft.setNode(this.rect);
        this.ft.play();
        this.transition();
        this.ft.setNode(this.circle);
        this.ft.play();
        this.transition();
        this.ft.setNode(this.diamond);
        this.ft.play();

        this.transition();
        this.ft.setNode(this.face);
        this.ft.setFromValue(0);
        this.ft.setToValue(1.0);
        this.ft.setAutoReverse(true);
        this.ft.setCycleCount(Constants.ANIM_CYCLE);
        this.ft.play();

        this.ft.setOnFinished(e -> this.removeEnemy(enemypane));
    }

    /**
     * This method removes all the components of the Enemy from the enemyPane.
     */
    public void removeEnemy(Pane enemyPane) {
        enemyPane.getChildren().removeAll(this.pkEnemy, this.inEnemy, this.pumEnemy, this.stemEnemy,
                this.triangle, this.circle, this.diamond, this.rect, this.face);
    }

}


