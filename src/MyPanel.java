import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.Arrays;

public class MyPanel extends JPanel implements ActionListener, KeyListener ,MouseListener {

    int PANEL_WIDTH = 1000;
    int PANEL_HEIGHT = 800;
    double xRes = PANEL_WIDTH;
    double yRes = PANEL_HEIGHT;
    double xOff = 0;
    double yOff = 0;
    int maxIterations = 100;
    double zoom = 2;
    BufferedImage img = new BufferedImage(PANEL_WIDTH, PANEL_HEIGHT, BufferedImage.TYPE_INT_RGB);
    Timer timer = new Timer(1000, this);



    MyPanel() {

        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);
        this.addMouseListener(this);
        timer = new Timer(1, this);
        timer.start();
    }

    public void paint(Graphics g) {
        super.paint(g);
        for (int x = 0; x < PANEL_WIDTH; x++) {
            for (int y = 0; y < PANEL_HEIGHT; y++) {
                double sizedX = (x / xRes)*zoom*2-zoom+xOff;
                double sizedY = (y / yRes)*zoom*2-zoom+yOff;
                double x_ = 0;
                double y_ = 0;
                int iter = 0;
                double xtemp;
                maxIterations = (int) Math.sqrt((1/zoom))+100;
                while (Math.pow(x_, 2) + Math.pow(y_, 2) <= 4 && iter < maxIterations) {
                    xtemp = Math.pow(x_, 2) - Math.pow(y_, 2) + sizedX;
                    y_ = 2 * x_ * y_ + sizedY;
                    x_ = xtemp;
                    iter++;
                }
//                g.setColor(rainbowFromValue(iter/4.0));
//                //g.setColor(Color.getHSBColor((float) iter /40,1,1));
//                if(iter==maxIterations) {g.setColor(Color.BLACK);}
//                g.drawLine(x, y, x, y);
//                g.setColor(Color.black);
                img.setRGB(x,y,rainbowFromValue(iter!=maxIterations?iter/4.0:0.1011).getRGB());
            }
        }
        g.drawImage(img, 0, 0, this);
    }
    public Color rainbowFromValue(double x) {
        int red = (int) (255*(Math.cos(x)+1)/2);
        int green = (int) (255*(Math.cos(x+1)+1)/2);
        int blue = (int) (255*(Math.cos(x+2)+1)/2);
        return x ==.1011?(Color.black):(new Color(red, green, blue));
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()) {
            case 45: zoom-=zoom/2.0; break;
            case 61: zoom+=zoom/2.0; break;
            case 87: yOff-=zoom/10; break;
            case 65: xOff-=zoom/10; break;
            case 83: yOff+=zoom/10; break;
            case 68: xOff+=zoom/10; break;
            case 82: xOff=0; yOff=0; zoom=2; break;
        }
        System.out.println(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}