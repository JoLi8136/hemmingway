package cartoon;

import javafx.scene.layout.Pane;

public interface Animatable {
    public void setUp(Pane pane);
    public void setLoc();
    public void move();
    public void transition();
}
