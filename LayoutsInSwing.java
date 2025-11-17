    import javax.swing.*;
    import java.awt.*;

    public class LayoutsInSwing {
        public static void main(String[] args) {
            JFrame frame = new JFrame("Layouts in Swing");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 200);

            // FlowLayout
            JPanel flowPanel = new JPanel(new FlowLayout());
            flowPanel.add(new JButton("Button 1"));
            flowPanel.add(new JButton("Button 2"));
            frame.add(flowPanel, BorderLayout.NORTH);

            // BorderLayout
            JPanel borderPanel = new JPanel(new BorderLayout());
            borderPanel.add(new JButton("North"), BorderLayout.NORTH);
            borderPanel.add(new JButton("South"), BorderLayout.SOUTH);
            borderPanel.add(new JButton("East"), BorderLayout.EAST);
            borderPanel.add(new JButton("West"), BorderLayout.WEST);
            borderPanel.add(new JButton("Center"), BorderLayout.CENTER);
            frame.add(borderPanel, BorderLayout.CENTER);

            frame.setVisible(true);
        }
    }
