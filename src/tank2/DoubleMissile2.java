package tank2;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.image.ImageObserver;

public class DoubleMissile2 {
    int x;
    int y;
    static int SPEED = 5;
    static int WIDTH = 15;
    static int HEIGHT = 15;
    boolean live = true;
    static int fit = 20;
    DoubleTank2.Direction kdirection;
    private DoubleTank2 owner;  // 新增的属性，用于记录发射者

    public boolean isLive() {
        return this.live;
    }

    public static void setFit(int fit1) {
        fit = fit1;
    }

    public static int getFit() {
        return fit;
    }

    public DoubleMissile2(int x, int y, DoubleTank2.Direction kdirection, DoubleTank2 doubleTank2) {
        this.x = x;
        this.y = y;
        this.kdirection = kdirection;
        this.owner = owner;  // 在构造时设置 owner
    }

    public void draw(Graphics g) {
        if (this.live) {
            Image bulletImg;
            if (fit == 20) {
                bulletImg = Toolkit.getDefaultToolkit().getImage("images/bullet/power2.gif");
            } else {
                bulletImg = Toolkit.getDefaultToolkit().getImage("images/bullet/a.gif");
            }

            g.drawImage(bulletImg, this.x, this.y, WIDTH, HEIGHT, (ImageObserver)null);
            this.move();
        }
    }

    void move() {
        switch (this.kdirection) {
            case U:
                this.y -= SPEED;
                break;
            case D:
                this.y += SPEED;
                break;
            case L:
                this.x -= SPEED;
                break;
            case R:
                this.x += SPEED;
                break;
            case LU:
                this.x -= SPEED;
                this.y -= SPEED;
                break;
            case LD:
                this.x -= SPEED;
                this.y += SPEED;
                break;
            case RU:
                this.x += SPEED;
                this.y -= SPEED;
                break;
            case RD:
                this.x += SPEED;
                this.y += SPEED;
            case STOP:
        }

        if (this.x < 0 || this.y < 0 || this.x > 800 || this.y > 600) {
            this.live = false;
        }
    }

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, WIDTH, HEIGHT);
    }

    public boolean hitTank(DoubleTank1 dt1) {
        if (this.live && this.getRect().intersects(dt1.getRect()) && dt1.isLive()) {
            this.live = false;
            (new Thread(new Music("music/explode.wav"))).start();
            dt1.setLife(dt1.getLife() - getFit());
            if (dt1.getLife() <= 0) {
                dt1.setLife(0);
                dt1.setLive(false);
            }

            Explode e = new Explode(this.x, this.y);
            DoubleFrame.explodes.add(e);
        }

        return false;
    }

    // 新增方法：返回发射者
    public DoubleTank2 getOwner() {
        return owner;
    }
}
