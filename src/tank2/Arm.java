//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.ImageObserver;
import java.util.Random;
import javax.swing.ImageIcon;

public class Arm {
    public static final int width = 36;
    public static final int length = 36;
    static Random r = new Random();
    static int x;
    static int y;
    private static Image armImag;

    static {
        x = r.nextInt(300) + 200;
        y = r.nextInt(300) + 200;
        armImag = (new ImageIcon("images/arm1.png")).getImage();
    }

    public Arm() {
    }

    public static void setArmSeat(int x1, int y1) {
        x = x1;
        y = y1;
    }

    public void draw(Graphics g) {
        g.drawImage(armImag, x, y, (ImageObserver)null);
    }

    public Rectangle getRect() {
        return new Rectangle(x, y, 36, 36);
    }
}
