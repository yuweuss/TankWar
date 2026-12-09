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

public class Tree {
    public static final int width = 40;
    public static final int length = 40;
    int x;
    int y;
    Image treeImag = (new ImageIcon("images/tree.gif")).getImage();

    public Tree(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        g.drawImage(this.treeImag, this.x, this.y, (ImageObserver)null);
    }

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, 40, 40);
    }
}
