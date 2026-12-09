//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.ImageObserver;

public class Explode {
    private int x;
    private int y;
    private boolean live = true;
    private int step = 0;
    private Image[] explosionImages;

    public Explode(int x, int y) {
        this.x = x;
        this.y = y;
        this.explosionImages = new Image[8];

        for(int i = 0; i < 8; ++i) {
            this.explosionImages[i] = Toolkit.getDefaultToolkit().getImage("images/blast/blast" + i + ".gif");
        }

    }

    public void draw(Graphics g) {
        if (this.live) {
            if (this.step == this.explosionImages.length) {
                this.live = false;
                this.step = 0;
                GameFrame.explodes.remove(this);
            } else {
                g.drawImage(this.explosionImages[this.step], this.x, this.y, (ImageObserver)null);
                ++this.step;
            }
        }
    }
}
