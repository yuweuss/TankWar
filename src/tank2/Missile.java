//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.image.ImageObserver;
import java.util.List;

public class Missile {
    int x;
    int y;
    static int hurt = 20;
    static int SPEED = 4;
    static int NSPEED = 4;
    static int count = 0;
    static int WIDTH = 15;
    static int HEIGHT = 15;
    static int missileColor = 0;
    boolean good;
    boolean live = true;
    Tank.Direction kdirection;

    public static void setMissileColor(int missileColor1) {
        missileColor = missileColor1;
    }

    public static int getCount() {
        return count;
    }

    public boolean isLive() {
        return this.live;
    }

    public static void setNspeed(int NSPEED1) {
        NSPEED = NSPEED1;
    }

    public static void setHurt(int hurt1) {
        hurt = hurt1;
    }

    public static int getHurt() {
        return hurt;
    }

    public Missile(int x, int y, Boolean good, Tank.Direction kdirection) {
        this.x = x;
        this.y = y;
        this.good = good;
        this.kdirection = kdirection;
    }

    public void draw(Graphics g) {
        if (this.live) {
            Image bulletImg;
            if (this.good) {
                bulletImg = Toolkit.getDefaultToolkit().getImage("images/bullet/bulletGreen.gif");
            } else {
                bulletImg = Toolkit.getDefaultToolkit().getImage("images/bullet/bulletYellow.gif");
            }

            g.drawImage(bulletImg, this.x, this.y, WIDTH, HEIGHT, (ImageObserver)null);
            this.move();
        }
    }

    void move() {
        if (!this.good) {
            SPEED = NSPEED;
        } else {
            SPEED = 5;
        }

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

        if (this.x < 0 || this.y < 0 || this.x > 1500 || this.y > 800) {
            this.live = false;
        }

    }

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, WIDTH, HEIGHT);
    }

    public boolean hitTank(Tank t) {
        if (this.live && this.getRect().intersects(t.getRect()) && t.isLive() && this.good != t.isGood()) {
            if (t.isGood()) {
                t.setLife(t.getLife() - hurt);
                if (t.getLife() <= 0) {
                    t.setLife(0);
                    t.setLive(false);
                }
            } else {
                t.setLive(false);
                ++count;
            }

            this.live = false;
            (new Thread(new Music("music/explode.wav"))).start();
            Explode e = new Explode(this.x, this.y);
            GameFrame.explodes.add(e);
            return true;
        } else {
            return false;
        }
    }

    public void hitTanks(List<Tank> tanks) {
        for(int i = 0; i < tanks.size(); ++i) {
            if (this.hitTank((Tank)tanks.get(i))) {
                tanks.remove(tanks.get(i));
            }
        }

    }

    public boolean hitWalls(Wall w) {
        if (this.live && this.getRect().intersects(w.getRect())) {
            this.live = false;
            GameFrame.walls.remove(w);
            return true;
        } else {
            return false;
        }
    }

    public boolean hitWalls(HardWall hw) {
        if (this.live && this.getRect().intersects(hw.getRect())) {
            this.live = false;
            return true;
        } else {
            return false;
        }
    }

    public boolean hitHome() {
        if (this.live && this.getRect().intersects(GameFrame.home.getRect())) {
            this.live = false;
            Home.setLive(false);
            return true;
        } else {
            return false;
        }
    }
}
