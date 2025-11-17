    import java.applet.Applet;
    import java.awt.*;

    public class ColorPaletteApplet extends Applet {
        public void paint(Graphics g) {
            Color[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.ORANGE};
            for (int i = 0; i < colors.length; i++) {
                g.setColor(colors[i]);
                g.fillRect(10 + i * 30, 10, 20, 20);
            }
        }
    }
