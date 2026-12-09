package tank2;

import java.awt.*;
import java.awt.image.ImageObserver;

public class DoubleMissile1 {
    int x;
    int y;
    static int SPEED = 5;
    static int WIDTH = 15;
    static int HEIGHT = 15;
    boolean live = true;
    static int fit = 20;
    DoubleTank1.Direction kdirection;
    private DoubleTank1 owner;  // 新增：记录发射者

    public boolean isLive() {
        return this.live;
    }

    public static void setFit(int fit1) {
        fit = fit1;
    }

    public static int getFit() {
        return fit;
    }

    public DoubleMissile1(int x, int y, DoubleTank1.Direction kdirection, DoubleTank1 owner) {
        this.x = x;
        this.y = y;
        this.kdirection = kdirection;
        this.owner = owner;  // 初始化 owner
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

    public boolean hitTank(DoubleTank2 dt2) {
        if (this.live && this.getRect().intersects(dt2.getRect()) && dt2.isLive()) {
            this.live = false;
            (new Thread(new Music("music/explode.wav"))).start();
            dt2.setLife(dt2.getLife() - getFit());
            if (dt2.getLife() <= 0) {
                dt2.setLife(0);
                dt2.setLive(false);
            }

            Explode e = new Explode(this.x, this.y);
            DoubleFrame.explodes.add(e);
        }

        return false;
    }

    // 新增方法：返回发射者
    public DoubleTank1 getOwner() {
        return owner;
    }
}
