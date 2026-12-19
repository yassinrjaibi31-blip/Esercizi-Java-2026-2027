import graphics.Color;
import graphics.Ellipse;
import graphics.Line;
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

        // porta
        Rectangle f5 = new Rectangle(263, 350, 70, 115);
        f5.setColor(new Color(224,120,57));
        f5.fill();

        //tetto
        Line l1 = new Line(155,270,300,120);
        l1.setColor(Color.BLACK);
        l1.draw();

        Line l2 = new Line(160,267,440,267);
        l2.setColor(Color.BLACK);
        l2.draw();

        Line l3 = new Line(300,120,440,270);
        l3.setColor(Color.BLACK);
        l3.draw();

        Rectangle x7 = new Rectangle(0,450, 600, 100);
        x7.setColor(Color.GREEN);
        x7.fill();

        Line l4 = new Line(220,322,260,322);
        l4.setColor(Color.BLACK);
        l4.draw();

        Line l5 = new Line(245,320,245,345);
        l5.setColor(Color.BLACK);
        l5.draw();
    }
}
