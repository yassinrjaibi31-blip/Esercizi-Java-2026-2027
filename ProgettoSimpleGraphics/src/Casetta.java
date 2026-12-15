import graphics.Color;
import graphics.Ellipse;
import graphics.Rectangle;

public class Casetta {
    public static void main(String[] args) {

        Rectangle r = new Rectangle(0, 0, 600, 600);
        r.setColor(Color.BLACK);
        r.draw();

        // Sole
        Ellipse e1 = new Ellipse(490, 30, 75, 75);
        e1.setColor(Color.YELLOW);
        e1.fill();

        // Casa
        Rectangle f2 = new Rectangle(200, 267, 200, 200);
        f2.setColor(Color.ORANGE);
        f2.fill();

        // Finestra sinistra
        Rectangle c3 = new Rectangle(220, 300, 45, 45);
        c3.setColor(Color.BLUE);
        c3.fill();

        // Finestra destra
        Rectangle d4 = new Rectangle(335, 300, 45, 45);
        d4.setColor(Color.BLUE);
        d4.fill();

        //porta
        Rectangle f7 = new Rectangle(263, 350, 70, 115);
        f7.setColor(new Color(224,120,57));
        f7.fill();
    }
}
