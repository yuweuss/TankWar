//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.ImageObserver;
import javax.swing.ImageIcon;

public class Home {
    static int x = 680;
    static int y = 330;
    public static final int width = 45;
    public static final int length = 45;
    static boolean live = true;
    Image homeImags = (new ImageIcon("images/home.gif")).getImage();

    public Home() {
    }

    public boolean isLive() {
        return live;
    }

    public static void setLive(boolean live1) {
        live = live1;
    }

    public static void setHomeLocation(int x1, int y1) {
        x = x1;
        y = y1;
    }

    public void draw(Graphics g) {
        if (live) {
            g.drawImage(this.homeImags, x, y, (ImageObserver)null);
        } else {
            GameFrame.hero.setLife(0);
            GameFrame.hero.setLive(false);
        }

    }

    public Rectangle getRect() {
        return new Rectangle(x, y, 45, 45);
    }
}
