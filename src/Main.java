import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public static final int windowWidth = 1280;
    public static final int windowHeight = 720;

    public Main(){
        setTitle("Paint by Dimka");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(windowWidth, windowHeight);
        setLocation((Toolkit.getDefaultToolkit().getScreenSize().width - windowWidth)/2, (Toolkit.getDefaultToolkit().getScreenSize().height - windowHeight)/2);
        add(new Draw());
        setVisible(true);
    }

    public static void main(String[] args) {
        Main mw = new Main();
    }
}