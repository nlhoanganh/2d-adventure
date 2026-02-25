import javax.swing.JPanel;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    final int originalTileSize = 16;
    final int scale = 3;

    final int tileSize = originalTileSize * scale;
    final int maxScreenCol = 16;
    final int maxScreenRow = 12;

    final int screenWidth = maxScreenCol * tileSize;
    final int screenHeight = maxScreenRow * tileSize;

    Thread gameThread;
    KeyHandler keyH;

    int x = 100;
    int y = 100;
    int speed = 1;


    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.keyH = new KeyHandler();
        this.addKeyListener(this.keyH);
        this.setFocusable(true);
    }

    public void startGameThread() {
        this.gameThread = new Thread(this);
        this.gameThread.start();
    }

    @Override
    public void run() {
        final int FPS = 60;
        final float intervalTime = (float) 1000000000 /FPS;
        float nextDrawTime = System.nanoTime() + intervalTime;

        while (this.gameThread != null) {
            // Update game data
            this.update();
            // Paint the screen
            this.repaint();
        }
    }



    public void update(){


        if (keyH.isDownPressed()) {
            y += speed;
        } else if (keyH.isLeftPressed()) {
            x -= speed;
        } else if (keyH.isRightPressed()) {
            x += speed;
        } else if (keyH.isUpPressed()) {
            y -= speed;
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);
        g2d.fillRect(x, y, tileSize, tileSize);

        g2d.dispose();
    }
}
