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

public class HardWall {
    public static final int width = 37;
    public static final int length = 37;
    private int x;
    private int y;
    Image hWallImag = (new ImageIcon("images/hWall.gif")).getImage();

    public HardWall(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        g.drawImage(this.hWallImag, this.x, this.y, (ImageObserver)null);
    }

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, 37, 37);
    }
}
