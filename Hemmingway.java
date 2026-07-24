package cartoon;

import javafx.animation.*;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

/**
 * This class is my Hemmingway class that implements methods from the interface Animatable.
 */
public class Hemmingway implements Animatable{
    private Ellipse ell;
    private Ellipse ip;
    private Ellipse se;
    private Rectangle mouth;
    private Rectangle tongue;
    private Rectangle stem;
    private Rectangle tooth1;
    private Rectangle tooth2;
    private Circle eye1;
    private Circle eye2;
    private Line line;
    private Rectangle handLeft;
    private Rectangle handRight;
    private Line dead1;
    private Line dead2;
    private Line dead3;
    private Line dead4;
    private ScaleTransition st;
    private TranslateTransition tt;
    private RotateTransition rt;

    /**
     * The class constructor calls the setUp() method which creates Hemmingway and adds it to the
     * pumpkinPane.
     */
    public Hemmingway(Pane pumpkinPane) {
        this.setUp(pumpkinPane);
    }

    /**
     * This method creates Hemmingway by creating every shape that makes up the composite shape,
     * and adds all the shapes to the pumpkinPane.
     */
    @Override
    public void setUp(Pane myPane) {
        this.ell = new Ellipse(Constants.HEM_CENTER_XLOC, Constants.HEM_CENTER_YLOC,
                Constants.HEM_ELL_XRAD, Constants.HEM_ELL_YRAD);
        this.ell.setFill(Constants.HEM_COLOR);
        this.ell.setStroke(Constants.HEM_DARK_COLOR);
        this.ell.setStrokeWidth(Constants.STROKE_WIDTH);

        this.ip = new Ellipse(Constants.HEM_IP_XLOC,
                Constants.HEM_CENTER_YLOC,
                Constants.HEM_IPSE_XRAD, Constants.HEM_ELL_YRAD);
        this.ip.setFill(Constants.HEM_COLOR);
        this.ip.setStroke(Constants.HEM_DARK_COLOR);
        this.ip.setStrokeWidth(Constants.STROKE_WIDTH);

        this.se = new Ellipse(Constants.HEM_SE_XLOC,
                Constants.HEM_CENTER_YLOC,
                Constants.HEM_IPSE_XRAD, Constants.HEM_ELL_YRAD);
        this.se.setFill(Constants.HEM_COLOR);
        this.se.setStroke(Constants.HEM_DARK_COLOR);
        this.se.setStrokeWidth(Constants.STROKE_WIDTH);

         this.handLeft =
                new Rectangle(Constants.HEM_HANDL_XLOC,
                        Constants.HEM_HAND_YLOC, Constants.HEM_HAND_WIDTH,
                        Constants.HEM_HAND_HEIGHT);
        this.handLeft.setArcWidth(Constants.RECT_ARC_WIDTH);
        this.handLeft.setArcHeight(Constants.RECT_ARC_HEIGHT);
        this.handLeft.setFill(Constants.HEM_COLOR);
        this.handLeft.setRotate(-Constants.ROTATE);

        this.handRight =
                new Rectangle(Constants.HEM_HANDR_XLOC,
                        Constants.HEM_HAND_YLOC,
                        Constants.HEM_HAND_WIDTH, Constants.HEM_HAND_HEIGHT);
        this.handRight.setArcWidth(Constants.RECT_ARC_WIDTH);
        this.handRight.setArcHeight(Constants.RECT_ARC_HEIGHT);
        this.handRight.setFill(Constants.HEM_COLOR);
        this.handRight.setRotate(Constants.ROTATE);

        this.mouth = new Rectangle(Constants.HEM_MOUTH_XLOC,
                 Constants.HEM_TOOTH_YLOC, Constants.HEM_MOUTH_WIDTH, Constants.HEM_MOUTH_HEIGHT);
        this.mouth.setFill(Constants.HEM_DARK_COLOR);

        this.tongue = new Rectangle(Constants.HEM_TONGUE_XLOC,
                Constants.HEM_TONGUE_YLOC, Constants.HEM_TONGUE_WIDTH,
                Constants.HEM_TONGUE_HEIGHT);
        this.tongue.setArcWidth(Constants.RECT_ARC_WIDTH);
        this.tongue.setArcHeight(Constants.RECT_ARC_HEIGHT);
        this.tongue.setFill(Constants.HEM_COLOR);
        this.tongue.setStroke(Constants.HEM_DARK_COLOR);
        this.tongue.setStrokeWidth(Constants.STROKE_WIDTH);

        this.stem = new Rectangle(Constants.HEM_STEM_XLOC,
                Constants.HEM_STEM_YLOC, Constants.HEM_STEM_WIDTH,
                Constants.HEM_STEM_HEIGHT);
        this.stem.setFill(Constants.STEM_COLOR);

        this.tooth1 = new Rectangle(Constants.HEM_TOOTH_XLOC,
                Constants.HEM_TOOTH_YLOC, Constants.HEM_TEETH_WIDTH,
                Constants.HEM_TOOTH1_HEIGHT);
        this.tooth1.setFill(Constants.HEM_TEETH_COLOR);
        this.tooth2 = new Rectangle(Constants.HEM_CENTER_XLOC,
                 Constants.HEM_TOOTH_YLOC, Constants.HEM_TEETH_WIDTH,
                Constants.HEM_TOOTH2_HEIGHT);
        this.tooth2.setFill(Constants.HEM_TEETH_COLOR);

        this.eye1 = new Circle(Constants.HEM_EYE1_XLOC,
                Constants.HEM_EYE_YLOC, Constants.HEM_EYE_RADIUS, Constants.STEM_COLOR);
        this.eye2 = new Circle(Constants.HEM_EYE2_XLOC,
                Constants.HEM_EYE_YLOC, Constants.HEM_EYE_RADIUS, Constants.STEM_COLOR);

        this.line = new Line(Constants.HEM_CENTER_XLOC,
                Constants.HEM_LINE_1LOC,
                Constants.HEM_CENTER_XLOC, Constants.HEM_LINE_2LOC);
        this.line.setStroke(Constants.HEM_TEETH_COLOR);
        this.line.setStrokeWidth(Constants.STROKE_WIDTH);

        this.dead1 = new Line(Constants.HEM_DEAD_EYE1_X1LOC, Constants.HEM_DEAD_EYE_Y1LOC,
                Constants.HEM_DEAD_EYE1_X2LOC,
                -4);
        this.dead1.setStroke(Constants.DEAD_COLOR);
        this.dead1.setStrokeWidth(Constants.DEAD_STROKE);
        this.dead1.setOpacity(0);
        this.dead2 = new Line(Constants.HEM_DEAD_EYE1_X1LOC, Constants.HEM_DEAD_EYE_Y2LOC, Constants.HEM_DEAD_EYE1_X2LOC, Constants.HEM_DEAD_EYE_Y1LOC);
        this.dead2.setStroke(Constants.DEAD_COLOR);
        this.dead2.setStrokeWidth(Constants.DEAD_STROKE);
        this.dead2.setOpacity(0);
        this.dead3 = new Line(Constants.HEM_DEAD_EYE2_X1LOC, Constants.HEM_DEAD_EYE_Y1LOC, Constants.HEM_DEAD_EYE2_X2LOC,
                Constants.HEM_DEAD_EYE_Y2LOC);
        this.dead3.setStroke(Constants.DEAD_COLOR);
        this.dead3.setStrokeWidth(Constants.DEAD_STROKE);
        this.dead3.setOpacity(0);
        this.dead4 = new Line(Constants.HEM_DEAD_EYE2_X1LOC, Constants.HEM_DEAD_EYE_Y2LOC,
                Constants.HEM_DEAD_EYE2_X2LOC,
                Constants.HEM_DEAD_EYE_Y1LOC);
        this.dead4.setStroke(Constants.DEAD_COLOR);
        this.dead4.setStrokeWidth(Constants.DEAD_STROKE);
        this.dead4.setOpacity(0);

        myPane.getChildren().addAll(this.handLeft, this.handRight, this.ip, this.se, this.ell,
                this.mouth, this.tongue, this.stem, this.tooth1, this.tooth2, this.eye1, this.eye2,
                this.line,this.dead1, this.dead2, this.dead3, this.dead4);
    }

    /**
     * This method creates the translate and rotate transition which changes the y coordinates to
     * animate Hemmingway when an enemy is caught.
     */
    @Override
    public void setLoc() {
        this.tt = new TranslateTransition(Duration.millis(Constants.HEM_ANIM_TIME));
        this.tt.setFromX(0);
        this.tt.setFromY(0);
        this.tt.setToY(Constants.HEM_ANIM_LOC);
        this.tt.setCycleCount(Constants.ANIM_CYCLE);
        this.tt.setAutoReverse(true);

        this.rt = new RotateTransition(Duration.millis(Constants.HEM_ANIM_TIME));
        this.rt.setFromAngle(0);
        this.rt.setCycleCount(Constants.ANIM_CYCLE);
        this.rt.setAutoReverse(true);
        this.rt.play();
    }

    /**
     * This method calls setLoc() to animate Hemmingway moving his arms and tongue.
     */
    @Override
    public void move() {
        this.setLoc();
        this.tt.setNode(this.handLeft);
        this.tt.setToX(Constants.HEM_ANIM_LOC);
        this.tt.play();
        this.setLoc();
        this.rt.setNode(this.handLeft);
        this.rt.setToAngle(-Constants.HEM_ANIM_ANGLE);
        this.rt.play();

        this.setLoc();
        this.tt.setNode(this.handRight);
        this.tt.setToX(-Constants.HEM_ANIM_LOC);
        this.tt.play();
        this.setLoc();
        this.rt.setNode(this.handRight);
        this.rt.setToAngle(Constants.HEM_ANIM_ANGLE);
        this.rt.play();

        this.setLoc();
        this.tt.setNode(this.tongue);
        this.tt.play();

        this.setLoc();
        this.tt.setNode(this.line);
        this.tt.play();
    }

    /**
     * This method creates a new scale transition that grows.
     */
    @Override
     public void transition() {
        this.st = new ScaleTransition(Duration.millis(Constants.HEM_ANIM_TIME));
        this.st.setFromX(1);
        this.st.setFromY(1);
        this.st.setToX(1.5);
        this.st.setToY(1.5);
        this.st.setAutoReverse(true);
        this.st.setCycleCount(Constants.ANIM_CYCLE);

    }

    /**
     * This method calls transition() to animate Hemmingway widening his eyes widen when an enemy is
     * missed and wiggling a tooth.
     */
     public void missedEnemyAnimation() {
         this.transition();
         this.st.setNode(this.eye1);
         this.st.play();
         this.transition();
         this.st.setNode(this.eye2);
         this.st.play();

         this.setLoc();
         this.rt.setNode(this.tooth1);
         this.rt.setToAngle(20);
         this.rt.play();
     }

    /**
     * This helper method changes setLoc() for the winningAnimation().
     */
     public void setLocChange() {
         this.setLoc();

         this.tt.setCycleCount(Animation.INDEFINITE);
         this.tt.setToY(-Constants.HEM_ANIM_LOC);

         this.rt.setCycleCount(Animation.INDEFINITE);

         this.transition();

         this.st.setCycleCount(Animation.INDEFINITE);
         this.st.setToX(1.05);
         this.st.setToY(1.05);

     }

    /**
     * This method calls setLocChange() to animate Hemmingway raising his arm and moving his tongue
     * up.
     */
     public void winningAnimation() {
         this.setLocChange();
         this.tt.setNode(this.handLeft);
         this.tt.play();

         this.setLocChange();
         this.rt.setNode(this.handLeft);
         this.rt.setToAngle(Constants.HEM_ANIM_ANGLE);
         this.rt.play();

         this.setLocChange();
         this.tt.setNode(this.handRight);
         this.tt.play();

         this.setLocChange();
         this.rt.setNode(this.handRight);
         this.rt.setToAngle(-Constants.HEM_ANIM_ANGLE);
         this.rt.play();

         this.setLocChange();
         this.st.setNode(this.tongue);
         this.st.play();

         this.setLocChange();
         this.st.setNode(this.line);
         this.st.play();

         this.setLocChange();
         this.tt.setNode(this.tongue);
         this.tt.play();

         this.setLocChange();
         this.tt.setNode(this.line);
         this.tt.play();
     }

    /**
     * This method calls setLoc() to animate Hemmingway losing a tooth and dying with red crosses
     * on his two eyes.
     */
    public void losingAnimation() {
        this.dead1.setOpacity(100);
        this.dead2.setOpacity(100);
        this.dead3.setOpacity(100);
        this.dead4.setOpacity(100);

        this.setLoc();
        this.rt.setNode(this.tooth1);
        this.rt.setToAngle(40);
        this.rt.setCycleCount(4);
        this.rt.play();

        this.setLoc();
        this.tt.setNode(this.tooth1);
        this.tt.setToY(100);
        this.tt.setDelay(Duration.seconds(1));
        this.tt.setCycleCount(1);
        this.tt.setAutoReverse(false);
        this.tt.play();
    }
}
