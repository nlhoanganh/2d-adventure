import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    private boolean isUpPressed;
    private boolean isDownPressed;
    private boolean isLeftPressed;
    private boolean isRightPressed;

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W -> this.isUpPressed = true;
            case KeyEvent.VK_A -> this.isLeftPressed = true;
            case KeyEvent.VK_S -> this.isDownPressed = true;
            case KeyEvent.VK_D -> this.isRightPressed = true;
            default -> System.out.println("Key is not bound: " + e.getKeyChar());
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W -> this.isUpPressed = false;
            case KeyEvent.VK_A -> this.isLeftPressed = false;
            case KeyEvent.VK_S -> this.isDownPressed = false;
            case KeyEvent.VK_D -> this.isRightPressed = false;
            default -> System.out.println("Key is not bound: " + e.getKeyChar());
        }
    }

    public boolean isUpPressed() {
        return isUpPressed;
    }

    public boolean isDownPressed() {
        return isDownPressed;
    }

    public boolean isLeftPressed() {
        return isLeftPressed;
    }

    public boolean isRightPressed() {
        return isRightPressed;
    }
}
