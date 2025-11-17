    import javax.swing.*;
    import java.awt.*;

    public class SwingControls {
        public static void main(String[] args) {
            JFrame frame = new JFrame("Swing Controls");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 200);

            JPanel panel = new JPanel();
            panel.add(new JLabel("Label"));
            panel.add(new JTextField("Text Field"));
            panel.add(new JCheckBox("Check Box"));
            panel.add(new JRadioButton("Radio Button"));
            panel.add(new JButton("Button"));

            frame.add(panel);
            frame.setVisible(true);
        }
    }
