import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Draw extends JPanel implements MouseMotionListener {
    private Color color = Color.RED;
    private int pixelWidth = 5;

    public Draw(){
        addMouseMotionListener(this);
    }

    private void drawPoint(Graphics graphics, int x, int y){
        graphics.setColor(color);
        graphics.fillRect(x, y, pixelWidth, pixelWidth);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        drawPoint(getGraphics(), e.getX(), e.getY());
    }

    @Override
    public void mouseMoved(MouseEvent e) {}
}
