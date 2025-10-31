//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.ImageObserver;
import java.util.Random;
import javax.swing.ImageIcon;

public class DoubleTank2 implements KeyListener {
    boolean player;
    private int x;
    private int y;
    private int oldX;
    private int oldY;
    static int SPEED = 4;
    private int life;
    private boolean live;
    boolean bU;
    boolean bD;
    boolean bL;
    boolean bR;
    private Direction direction;
    private Direction kdirection;
    static Image[] tanksImages = null;

    static {
        tanksImages = new Image[]{(new ImageIcon("images/WtankU.gif")).getImage(), (new ImageIcon("images/WtankD.gif")).getImage(), (new ImageIcon("images/WtankL.gif")).getImage(), (new ImageIcon("images/WtankR.gif")).getImage(), (new ImageIcon("images/WtankLU.gif")).getImage(), (new ImageIcon("images/WtankLD.gif")).getImage(), (new ImageIcon("images/WtankRU.gif")).getImage(), (new ImageIcon("images/WtankRD.gif")).getImage()};
    }

    private boolean moving;

    public void setX(int x) {
        this.x = x;
    }

    public int getX() {
        return this.x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getY() {
        return this.y;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public int getLife() {
        return this.life;
    }

    public void setLive(boolean live) {
        this.live = live;
    }

    public boolean isLive() {
        return this.live;
    }

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, 40, 40);
    }

    public DoubleTank2(int x, int y) {
        this.player = false;
        this.life = 200;
        this.live = true;
        this.bU = false;
        this.bD = false;
        this.bL = false;
        this.bR = false;
        this.direction = DoubleTank2.Direction.STOP;
        this.kdirection = DoubleTank2.Direction.U;
        this.x = x;
        this.y = y;
        this.oldX = x;
        this.oldY = y;
    }

    public DoubleTank2(int x, int y, Direction direction) {
        this(x, y);
        this.direction = direction;
    }

    public void draw(Graphics g) {
        if (this.live) {
            switch (this.kdirection) {
                case U:
                    g.drawImage(tanksImages[0], this.x, this.y, (ImageObserver)null);
                    break;
                case D:
                    g.drawImage(tanksImages[1], this.x, this.y, (ImageObserver)null);
                    break;
                case L:
                    g.drawImage(tanksImages[2], this.x, this.y, (ImageObserver)null);
                    break;
                case R:
                    g.drawImage(tanksImages[3], this.x, this.y, (ImageObserver)null);
                    break;
                case LU:
                    g.drawImage(tanksImages[4], this.x, this.y, (ImageObserver)null);
                    break;
                case LD:
                    g.drawImage(tanksImages[5], this.x, this.y, (ImageObserver)null);
                    break;
                case RU:
                    g.drawImage(tanksImages[6], this.x, this.y, (ImageObserver)null);
                    break;
                case RD:
                    g.drawImage(tanksImages[7], this.x, this.y, (ImageObserver)null);
            }
        }

        this.move();
    }

    void move() {
        this.oldX = this.x;
        this.oldY = this.y;
        switch (this.direction) {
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

        if (this.direction != DoubleTank2.Direction.STOP) {
            this.kdirection = this.direction;
        }

        if (this.x < 0) {
            this.x = 0;
        }

        if (this.y < 0) {
            this.y = 0;
        }

        if (this.x > 758) {
            this.x = 758;
        }

        if (this.y > 511) {
            this.y = 511;
        }

    }

    public DoubleMissile2 fire() {
        int x = this.x + 15;
        int y = this.y + 15;
        DoubleMissile2 m2 = new DoubleMissile2(x, y, this.kdirection, this);  // 传入 owner
        DoubleFrame.missiles2.add(m2);
        return m2;
    }


    public void locateDirection() {
        if (this.bL && !this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank2.Direction.L;
        } else if (this.bL && this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank2.Direction.LU;
        } else if (!this.bL && this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank2.Direction.U;
        } else if (!this.bL && this.bU && this.bR && !this.bD) {
            this.direction = DoubleTank2.Direction.RU;
        } else if (!this.bL && !this.bU && this.bR && !this.bD) {
            this.direction = DoubleTank2.Direction.R;
        } else if (!this.bL && !this.bU && this.bR && this.bD) {
            this.direction = DoubleTank2.Direction.RD;
        } else if (!this.bL && !this.bU && !this.bR && this.bD) {
            this.direction = DoubleTank2.Direction.D;
        } else if (this.bL && !this.bU && !this.bR && this.bD) {
            this.direction = DoubleTank2.Direction.LD;
        } else if (!this.bL && !this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank2.Direction.STOP;
        }

    }

    private void changToOldDirection() {
        this.x = this.oldX;
        this.y = this.oldY;
    }

    public boolean eat(Arm arm) {
        if (this.live && this.getRect().intersects(arm.getRect())) {
            if (this.life <= 100) {
                this.life += 50;
            } else {
                this.life = 200;
            }

            (new Thread(new Music("music/eat.wav"))).start();
            DoubleMissile2.setFit(40);
            Random r = new Random();
            Arm.setArmSeat(r.nextInt(300) + 200, r.nextInt(300) + 200);
            return true;
        } else {
            return false;
        }
    }

    public boolean collideWithTanks(DoubleTank1 dt1) {
        if (this.live && dt1.isLive() && this.getRect().intersects(dt1.getRect())) {
            this.changToOldDirection();
            return true;
        } else {
            return false;
        }
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case 37:
                this.bL = true;
                break;
            case 38:
                this.bU = true;
                break;
            case 39:
                this.bR = true;
                break;
            case 40:
                this.bD = true;
                break;
            case 80:
                if (!this.live) {
                    return;
                }

                this.fire();
                (new Thread(new Music("music/fire.wav"))).start();
            case 82:
        }

        this.locateDirection();
    }

    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case 37:
                this.bL = false;
                break;
            case 38:
                this.bU = false;
                break;
            case 39:
                this.bR = false;
                break;
            case 40:
                this.bD = false;
        }

        this.locateDirection();
    }

    public void keyTyped(KeyEvent e) {
    }
    public void reset(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.life = 200;  // 回复满血
        this.direction = Direction.STOP;  // 停止状态
        this.kdirection = Direction.U;  // 默认朝上
        this.moving = false;

        // 清除自己发射的子弹
        DoubleFrame.missiles2.removeIf(m -> m.getOwner() == this);
    }


    static enum Direction {
        U,
        D,
        L,
        R,
        LU,
        LD,
        RU,
        RD,
        STOP;

        private Direction() {
        }
    }
}
