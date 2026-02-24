import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Display {
    public JFrame window;
    public JPanel main;

    public Display() {
        window = new JFrame();
        main = new JPanel();
        window.setVisible(true);
        window.setSize(800, 600);
        window.setTitle("JType");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        main.setFont(Constants.font);
        main.add(new JLabel("hi"));

        window.add(main);
    }
}