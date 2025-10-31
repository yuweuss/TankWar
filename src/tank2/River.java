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

public class River {
    public static final int riverWidth = 37;
    public static final int riverLength = 37;
    private int x;
    private int y;
    Image riverImag = (new ImageIcon("images/river.gif")).getImage();

    public River(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        g.drawImage(this.riverImag, this.x, this.y, (ImageObserver)null);
    }

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, 37, 37);
    }
}
